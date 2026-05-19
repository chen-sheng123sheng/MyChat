package com.example.client.common.utils

import android.util.Log

/**
 * 日志工具类，提供统一的日志记录功能
 * 支持不同级别的日志输出、开关控制、线程信息显示和格式化
 */
object LogUtil {
    // 日志开关，可在生产环境关闭
    var isDebug = true

    fun v(tag: String, message: String) {
        Log.v(tag, message)
    }

    /**
     * 简化的Verbose日志，自动获取调用者类名作为标签
     */
    fun v(message: String) {
        v(getCallerClassName(), message)
    }

    fun d(tag: String, message: String) {
        Log.d(tag, message)
    }
    /**
     * 简化的Debug日志，自动获取调用者类名作为标签
     */
    fun d(message: String) {
        d(getCallerClassName(), message)
    }

    fun i(tag: String, message: String) {
        Log.i(tag, message)
    }
    /**
     * 简化的Info日志，自动获取调用者类名作为标签
     */
    fun i(message: String) {
        i(getCallerClassName(), message)
    }

    fun w(tag: String, message: String) {
        Log.w(tag, message)
    }
    /**
     * 简化的Warn日志，自动获取调用者类名作为标签
     */
    fun w(message: String) {
        w(getCallerClassName(), message)
    }

    fun e(tag: String, message: String) {
        Log.e(tag, message)
    }
    /**
     * 简化的Error日志，自动获取调用者类名作为标签
     */
    fun e(message: String) {
        e(getCallerClassName(), message)
    }

    /**
     * 记录长日志，防止日志被截断
     * @param tag 标签名
     * @param message 长日志消息
     */
    fun longD(tag: String, message: String) {
        if (!isDebug) return

        val maxLength = 4000

        if (message.length <= maxLength) {
            Log.d(tag, message)
            return
        }

        var index = 0
        while (index < message.length) {
            val end = minOf(index + maxLength, message.length)
            Log.d(tag, message.substring(index, end))
            index = end
        }
    }

    /**
     * 获取调用者的类名
     */
    private fun getCallerClassName(): String {
        val stackTrace = Thread.currentThread().stackTrace
        for (element in stackTrace) {
            val className = element.className
            if (!className.contains("LogUtil") && !className.contains("Thread")) {
                return className.substringAfterLast(".").take(23) // 限制长度，避免过长的标签
            }
        }
        return "Unknown"
    }

}