package com.example.client.ui

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.content.ContextCompat
import com.example.client.common.utils.LogUtil
import com.example.client.ui.theme.ClientTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClientTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->

                }
            }
        }
    }

    // 麦克风权限请求器
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        if (isGranted) {
            // 权限已授予
            LogUtil.d(TAG, "麦克风权限已授予")
        } else {
            // 权限被拒绝
            LogUtil.e(TAG, "麦克风权限被拒绝")
            Toast.makeText(
                this,
                "需要麦克风权限才能使用语音唤醒功能",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    /**
     * 请求麦克风权限
     */
    private fun requestMicrophonePermission() {
        when {
            ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.RECORD_AUDIO
            ) == PackageManager.PERMISSION_GRANTED -> {
                // 权限已授予
                LogUtil.d(TAG, "麦克风权限已授予")
            }

            shouldShowRequestPermissionRationale(Manifest.permission.RECORD_AUDIO) -> {
                // 应该显示权限说明
                LogUtil.d(TAG, "显示麦克风权限说明")
                Toast.makeText(
                    this,
                    "需要麦克风权限才能使用语音唤醒功能",
                    Toast.LENGTH_SHORT
                ).show()
                requestPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            }

            else -> {
                // 首次请求权限
                LogUtil.d(TAG, "首次请求麦克风权限")
                requestPermissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        LogUtil.d(TAG, "MainActivity销毁，AI唤醒管理器资源已释放")
    }

    companion object {
        private const val TAG = "MainActivity"
    }
}