package com.example.client.common.base

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation3.runtime.NavKey
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

/**
 * 基础ViewModel类，实现MVI架构模式
 * @param S UI状态类型
 * @param I 用户意图类型
 */
abstract class BaseViewModel<S, I>(initialState: S) : ViewModel() {

    /**
     * 状态流 - 使用StateFlow保证状态一致性
     */
    protected val _uiState = MutableStateFlow(initialState)
    val uiState: StateFlow<S> = _uiState.asStateFlow()

    /**
     * 公用副作用流 - 使用Channel保证事件一次性消费
     */
    private val _effect = Channel<CommonEffect>()
    val effect: Flow<CommonEffect> = _effect.receiveAsFlow()

    /**
     * 处理用户意图的抽象方法，由子类实现
     */
    abstract fun processIntent(intent: I)

    /**
     * 路由跳转
     * @param route 路由路径
     */
    open fun navigateTo(navKey: NavKey) {
        sendEffect(CommonEffect.NavigateTo(navKey))
    }

    /**
     * 返回上一页面
     */
    open fun navigateBack() {
        sendEffect(CommonEffect.NavigateBack)
    }

    /**
     * 返回到首页
     */
    open fun navigateBackHome() {
        sendEffect(CommonEffect.NavigateBackHome)
    }

    /**
     * 显示Toast消息
     */
    open fun showToast(msg: String) {
        sendEffect(CommonEffect.ShowToast(msg))
    }

    /**
     * 更新状态
     * @param reducer 状态转换函数
     */
    protected fun updateState(reducer: S.() -> S) {
        val newState = _uiState.value.reducer()
        _uiState.value = newState
    }

    /**
     * 发送副作用
     * @param effect 副作用事件
     */
    open fun sendEffect(effect: CommonEffect) {
        viewModelScope.launch {
            _effect.send(effect)
        }
    }
}