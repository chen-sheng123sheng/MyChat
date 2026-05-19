package com.example.client.domain.repository

import com.example.client.data.api.ApiResult
import com.example.client.data.model.ForgetPwdRequest
import com.example.client.data.model.LoginEntity
import com.example.client.data.model.LoginRequest
import com.example.client.data.model.RegisterRequest
import com.example.client.data.model.VerificationCodeRequest

/**
 * 用户仓库接口
 * 定义用户相关的数据操作接口
 */
interface AuthRepository {
    /**
     * 用户登录
     *
     * @param loginRequest 登录请求对象
     * @return NetworkResponse<LoginResponse> 登录响应
     */
    suspend fun login(loginRequest: LoginRequest): ApiResult<LoginEntity>

    /**
     * 发送验证码
     *
     * @param verificationCodeRequest 验证码请求对象
     * @return NetworkResponse<Any> 验证码响应
     */
    suspend fun sendVerificationCode(verificationCodeRequest: VerificationCodeRequest): ApiResult<Any>

    /**
     * 用户注册
     *
     * @param registerRequest 注册请求对象
     * @return NetworkResponse<LoginResponse> 注册响应
     */
    suspend fun register(registerRequest: RegisterRequest): ApiResult<Any>

    /**
     * 忘记密码
     *
     * @param forgetPwdRequest 忘记密码请求对象
     * @return NetworkResponse<LoginResponse> 忘记密码响应
     */
    suspend fun forgetPwd(forgetPwdRequest: ForgetPwdRequest): ApiResult<Any>

    /**
     * 用户登出
     *
     * @return Boolean 是否登出成功
     */
    suspend fun logout(): Boolean
}