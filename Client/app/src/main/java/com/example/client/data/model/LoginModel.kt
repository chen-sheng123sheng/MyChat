package com.example.client.data.model

/**
 * 登录请求模型
 *
 * @property mobile 手机号
 * @property smsCode 验证码
 * @property password 密码
 * @property loginTypeCode 登录类型代码(1：手机号 + 验证码， 2: 手机号 + 密码)
 */
data class LoginRequest(
    val mobile: String,
    val smsCode: String = "",
    val password: String = "",
    val loginTypeCode: Int = 1,
    val userType: Int = 0
)

/**
 * 获取验证码请求模型
 *
 * @property mobile 手机号
 */
data class VerificationCodeRequest(val mobile: String)

/**
 * 注册请求模型
 *
 * @property mobile 手机号
 */
data class RegisterRequest(var mobile: String, var smsCode: String, var password: String,
                           var confirmPassword: String, var userType: String)



/**
 * 忘记密码请求模型
 * @property mobile 手机号
 */
data class ForgetPwdRequest(
    var mobile: String,
    var smsCode: String,
    var password: String,
    var confirmPassword: String
)

/**
 * 登录响应模型
 *@property avatar 头像
 * @property id 用户ID
 * @property isFirstLogin 是否首次登录
 * @property token 登录令牌
 * @property userName 用户名
 */
data class LoginEntity(
    val id: String,
    val studentId: Long,
    val isFirstLogin: Boolean,
    val isSetProfile: Boolean,
    val isNewRegistration: Boolean,
    val token: String,
    val avatar: String,
    val userName: String,
    val nickname: String,
)