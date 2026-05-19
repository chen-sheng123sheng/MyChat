package com.example.client.data.network

import okhttp3.Interceptor
import okhttp3.Response
import javax.inject.Inject
import javax.inject.Singleton

/**
 * 拦截器类，用于在HTTP请求中添加公共Header信息
 * 主要功能包括添加API密钥和认证Token到请求头中
 */
@Singleton
class HeaderInterceptor @Inject constructor(
) : Interceptor {

    companion object {
        const val HEADER_AUTHORIZATION = "Authorization"
    }

    /**
     * 拦截HTTP请求并添加公共Header
     *
     * @param chain 拦截器链，用于获取原始请求和继续请求处理
     * @return 处理后的响应结果
     */
    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()

        // 构建新的请求，添加公共Header
        val requestBuilder = originalRequest.newBuilder()

        // 如果存在认证token，添加到Header中
//        val token = getAuthToken()
//        if (token.isNotEmpty()) {
//            requestBuilder.header(HEADER_AUTHORIZATION, "Bearer $token")
//        }

        val request = requestBuilder.build()
        return chain.proceed(request)
    }


}
