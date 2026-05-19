package com.example.client.data.network

import com.example.client.common.utils.LogUtil
import okhttp3.logging.HttpLoggingInterceptor
import java.util.regex.Pattern
import javax.inject.Inject
import javax.inject.Singleton

/**
 * 网络配置类
 * 负责配置网络请求的日志拦截器、超时时间
 */
@Singleton
class NetworkConfig @Inject constructor() {

    /**
     * 创建日志拦截器
     * 自定义日志拦截器，只打印请求头、请求参数和响应参数，不打印响应头
     * 添加了二进制数据检测和字符编码处理，解决日志乱码问题
     */
    fun createLoggingInterceptor(): HttpLoggingInterceptor {
        // 跟踪当前是请求阶段还是响应阶段
        var isRequestPhase = false

        val loggingInterceptor = HttpLoggingInterceptor { message ->
            // 自定义日志输出，只打印重要信息
            if (isDebugBuild()) {
                // 过滤日志：只保留请求行、响应行、请求头、请求体和响应体
                when {
                    // 请求开始标记
                    message.startsWith("-->") -> {
                        isRequestPhase = true
                        LogUtil.d("Network_Request", message)
                    }
                    // 响应开始标记
                    message.startsWith("<--") -> {
                        isRequestPhase = false
                        LogUtil.d("Network_Request", message)
                    }
                    // 只打印请求头（包含Headers关键字），不打印响应头
                    message.contains(":")
                            && !message.startsWith("{")
                            && !message.startsWith("[")
                            && isRequestPhase
                            && !isBinaryData(message) -> {
                        LogUtil.d("Network_Request_Headers", message)
                    }
                    // 请求体或响应体（JSON格式）
                    message.startsWith("{") || message.startsWith("[") -> {
                        LogUtil.d("Network_Request_Body", message)
                    }
                }
            }
        }

        // 根据构建类型设置日志级别
        val logLevel = if (isDebugBuild()) {
            HttpLoggingInterceptor.Level.BODY
        } else {
            HttpLoggingInterceptor.Level.HEADERS
        }

        loggingInterceptor.level = logLevel
        return loggingInterceptor
    }

    /**
     * 检测是否为二进制数据
     * @param message 待检测的消息
     * @return 是否为二进制数据
     */
    private fun isBinaryData(message: String): Boolean {
        // 方法1：检查是否包含非打印字符（除了换行、回车、制表符）
        for (char in message) {
            if (char < 32.toChar() && char != '\n' && char != '\r' && char != '\t') {
                return true
            }
        }

        // 方法2：检查是否包含大量不可打印的控制字符
        val controlCharPattern = Pattern.compile("[\\x00-\\x08\\x0B\\x0C\\x0E-\\x1F\\x7F]")
        val matcher = controlCharPattern.matcher(message)
        if (matcher.find()) {
            return true
        }

        // 方法3：检查是否包含特定的二进制文件头
        val binaryHeaders = listOf(
            "PK\\x03\\x04", // ZIP
            "\\xff\\xd8",     // JPEG
            "\\x89PNG\\r\\n\\x1a\\n", // PNG
            "GIF87a",           // GIF
            "GIF89a",           // GIF
            "\\x1f\\x8b\\x08", // GZIP
            "\\x42\\x4d"      // BMP
        )

        for (header in binaryHeaders) {
            if (message.startsWith(header)) {
                return true
            }
        }

        return false
    }

    /**
     * 判断是否为调试构建
     * 这里使用BuildConfig.DEBUG，需要在app模块的build.gradle.kts中配置
     */
    private fun isDebugBuild(): Boolean {
        // 注意：需要在app模块的build.gradle.kts中添加以下配置：
        // buildFeatures {
        //     buildConfig = true
        // }
        return BuildConfig.DEBUG
    }

    /**
     * 网络请求超时时间配置
     */
    companion object {
        const val CONNECT_TIMEOUT = 160L // 连接超时时间（秒）
        const val READ_TIMEOUT = 160L    // 读取超时时间（秒）
        const val WRITE_TIMEOUT = 160L   // 写入超时时间（秒）
    }
}