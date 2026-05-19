package com.example.client.domain.usecase

import javax.inject.Inject

/**
 * 登录用例
 * 负责处理用户登录业务逻辑，调用仓库层进行登录等
 */
class AuthCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
}