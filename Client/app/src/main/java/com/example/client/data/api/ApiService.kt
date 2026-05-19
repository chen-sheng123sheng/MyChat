package com.example.client.data.api

import com.example.client.data.model.ForgetPwdRequest
import com.example.client.data.model.LoginEntity
import com.example.client.data.model.LoginRequest
import com.example.client.data.model.RegisterRequest
import com.example.client.data.model.VerificationCodeRequest
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * API服务接口，定义了与后端服务器通信的方法
 */
interface ApiService {
    /**
     * 用户登录接口
     * 向服务器发送用户登录请求，验证用户身份并获取访问令牌
     *
     * @param loginData 包含用户登录信息的请求体，通常包括用户名和密码
     * @return 返回登录结果，成功时包含用户信息和访问令牌，失败时包含错误信息
     */
    @POST("/system/auth/login")
    suspend fun login(@Body loginData: LoginRequest): ApiResult<LoginEntity>

    /**
     * 发送验证码接口
     * 发送验证码请求，用于用户注册或登录时获取验证码
     * @param verificationCodeRequest 验证码请求参数，包含手机号
     */
    @POST("/system/auth/send_verification_code_message")
    suspend fun sendVerificationCode(@Body verificationCodeRequest: VerificationCodeRequest): ApiResult<Any>

    /**
     * 用户注册接口
     * 创建用户注册请求，向服务器注册新用户
     * @param registerRequest 登录数据
     */
    @POST("/system/auth/register")
    suspend fun register(@Body registerRequest: RegisterRequest): ApiResult<Any>

    /**
     * 忘记密码接口
     * 忘记密码请求，向服务器请求忘记密码
     * @param forgetPwdRequest 登录数据
     * @return 登录结果
     */
    @POST("/system/auth/forgetPwd")
    suspend fun forgetPwd(@Body forgetPwdRequest: ForgetPwdRequest): ApiResult<Any>

}