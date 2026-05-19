package com.example.client

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * 应用程序入口类
 * 使用Hilt依赖注入框架进行Android应用初始化
 */
@HiltAndroidApp
class MyApplication : Application() {
    companion object {
        // 创建一个静态变量，用于保存应用程序实例
        lateinit var instance: MyApplication
    }
    init {
        instance = this
    }

    /**
     * 应用程序创建时的回调方法
     * 负责执行应用程序级别的初始化操作
     */
    override fun onCreate() {
        super.onCreate()
    }
}