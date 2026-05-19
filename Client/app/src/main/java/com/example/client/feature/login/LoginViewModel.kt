package com.example.client.feature.login

import com.example.client.common.base.BaseViewModel
import com.example.client.domain.usecase.AuthCase
import javax.inject.Inject


/**
 * 登录界面的ViewModel类，负责处理登录相关数据和状态管理
 * 该ViewModel使用了MVI架构模式，通过接收用户意图（LoginIntent）来更新UI状态（LoginUIState）
 * 并处理各种业务逻辑，如验证输入、获取验证码、执行登录/注册等操作。
 * @param authCase 认证用例，用于执行具体的用户认证操作，包括登录、注册等功能
 * @param loginReducer 登录状态处理器，用于处理登录相关的状态变更，确保状态转换的正确性
 */
class LoginViewModel @Inject constructor(
    private val authCase: AuthCase,
    private val loginReducer: LoginReducer,
) : BaseViewModel<LoginUIState, LoginIntent>(LoginUIState()) {

    override fun processIntent(intent: LoginIntent) {
        TODO("Not yet implemented")
    }

}