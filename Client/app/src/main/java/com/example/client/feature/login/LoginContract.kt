package com.example.client.feature.login


enum class LoginModel {
    EMAIL_LOGIN,      //短信登录
    PASSWORD_LOGIN,     //密码登录
    REGISTER,       // 注册
    FORGET_PASSWORD     //忘记密码
}


/**
 * 登录状态数据类，用于管理登录界面的状态
 * @param password 密码
 * @param isLoading 是否正在加载
 * @param errorMessage 错误信息
 * @param isLoginButtonEnabled 登录按钮是否可用，当用户名和密码都不为空时可用
 */
data class LoginUIState(
    val nickName: String = "", //用户昵称
    val model: LoginModel = LoginModel.EMAIL_LOGIN,//当前登录模式
    val email: String = "",//邮箱号
    val verificationCode: String = "",//验证码
    val password: String = "",//密码
    val confirmPassword: String = "",//确认密码
    //为不同模式添加独立的验证码状态
    val countdown: Int = 0, // 验证码倒计时（秒）
    val isVerificationCodeButtonEnabled: Boolean = true, // 获取验证码按钮是否可用
    val isLoading: Boolean = false,
    val errorMessage: String = "",
    val isLoginButtonEnabled: Boolean = false, // 登录/注册/按钮是否可用
    val isPasswordVisible: Boolean = false, // 密码是否可见
    val isConfirmPasswordVisible: Boolean = false, // 确认密码是否可见
    val isAgreementChecked: Boolean = false, // 协议是否已勾选
    val isCodeChecked: Boolean = false // 验证码验证是否通过
)

/**
 * 登录意图密封类
 * 定义了登录功能中可能发生的各种用户操作意图
 */
sealed class LoginIntent {
    /**
     * 切换登录模式
     */
    data class SwitchMode(val mode: LoginModel) : LoginIntent()

    /**
     * 更新用户昵称
     */
    data class UpdateNickName(val nickName: String) : LoginIntent()

    /**
     * 更新邮箱号
     */
    data class UpdateEmail(val email: String) : LoginIntent()

    /**
     * 更新验证码
     */
    data class UpdateVerificationCode(val code: String) : LoginIntent()

    /**
     * 更新密码
     */
    data class UpdatePassword(val password: String) : LoginIntent()

    /**
     * 更新确认密码
     */
    data class UpdateConfirmPassword(val password: String) : LoginIntent()

    /**
     * 获取验证码
     */
    data object GetVerificationCode : LoginIntent()

    /**
     * 验证码登录
     */
    data object SmsLogin : LoginIntent()

    /**
     * 密码登录
     */
    data object PasswordLogin : LoginIntent()

    /**
     * 注册
     */
    data object Register : LoginIntent()

    /**
     * 切换协议勾选状态
     */
    data object ToggleAgreementChecked : LoginIntent()

    /**
     * 打开隐私政策
     */
    data object OpenPrivacyPolicy : LoginIntent()

    /**
     * 打开用户协议
     */
    data object OpenUserAgreement : LoginIntent()

    /**
     * 重置密码
     */
    data object ResetPassword : LoginIntent()

    /**
     * 切换密码可见性
     */
    data object TogglePasswordVisibility : LoginIntent()

    /**
     * 切换确认密码可见性
     */
    data object ToggleConfirmPasswordVisibility : LoginIntent()
}

/**
 * 登录副作用密封类，定义了登录过程中可能产生的副作用效果
 */
sealed class LoginEffect {
    /**
     * 显示吐司消息效果
     * @param message 要显示的消息内容
     */
    data class ShowToast(val message: String) : LoginEffect()

    /**
     * 导航到首页效果
     */
    object NavigateToHome : LoginEffect()

    /**
     * 开始验证码倒计时
     */
    object StartCountdown : LoginEffect()

    /**
     * 倒计时结束
     */
    object CountdownFinish : LoginEffect()
}