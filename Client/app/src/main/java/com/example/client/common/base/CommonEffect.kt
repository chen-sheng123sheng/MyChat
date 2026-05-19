package com.example.client.common.base

import android.os.Bundle
import androidx.navigation3.runtime.NavKey

/**
 * 通用效果类，用于表示应用程序中的副作用操作
 */
open class CommonEffect {
    /**
     * 显示吐司消息效果
     * @param message 要显示的消息内容
     */
    data class ShowToast(val message: String) : CommonEffect()

    /**
     * 显示自定义吐司消息效果
     * @param message 要显示的消息内容
     */
    data class ShowCustomToast(val status: ToastStatus, val message: String) : CommonEffect()

    /**
     * 导航到指定路由的效果
     * @param key 要导航到的路由
     */
    data class NavigateTo(val key: NavKey) : CommonEffect()

    /**
     * 导航到指定路由的效果
     * @param route 要导航到的路由字符串
     */
    data class NavigateToWithArgs(val route: String, val args: Bundle) : CommonEffect()

    /**
     * 返回上一页面
     */
    object NavigateBack : CommonEffect()

    /**
     * 返回到首页
     */
    object NavigateBackHome : CommonEffect()

    object HideKeyboard : CommonEffect()

    object ScrollToBottom : CommonEffect()

}

/**
 * Toast 状态类型枚举
 */
enum class ToastStatus {
    /**
     * 成功状态
     */
    SUCCESS,
    /**
     * 错误状态
     */
    ERROR
}