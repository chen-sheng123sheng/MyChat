package com.example.client.di

import com.example.client.common.base.Constants
import com.example.client.data.api.ApiService
import com.example.client.data.network.HeaderInterceptor
import com.example.client.data.network.NetworkConfig
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import javax.inject.Qualifier
import javax.inject.Singleton


@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class DefaultRetrofit

/**
 * 网络模块，用于提供网络相关的依赖注入配置
 * 该模块使用Singleton作用域，确保在整个应用生命周期中只创建一次实例
 */
@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    /**
     * 提供配置好的OkHttpClient实例
     *
     * @param headerInterceptor 请求头拦截器，用于添加通用请求头
     * @param networkConfig 网络配置对象，包含超时设置和日志配置
     * @return 配置完成的OkHttpClient实例
     */
    @Provides
    @Singleton
    fun provideOkHttpClient(
        headerInterceptor: HeaderInterceptor,
        networkConfig: NetworkConfig
    ): OkHttpClient {
        // 配置OkHttpClient的各种超时时间和拦截器
        return OkHttpClient.Builder()
            .connectTimeout(NetworkConfig.CONNECT_TIMEOUT, TimeUnit.SECONDS)
            .readTimeout(NetworkConfig.READ_TIMEOUT, TimeUnit.SECONDS)
            .writeTimeout(NetworkConfig.WRITE_TIMEOUT, TimeUnit.SECONDS)
            .addInterceptor(headerInterceptor)
            .addInterceptor(networkConfig.createLoggingInterceptor())
            .build()
    }

    /**
     * 提供默认Retrofit实例
     *
     * @param okHttpClient 已配置的OkHttpClient，作为网络请求的底层实现
     * @return 配置完成的Retrofit实例
     */
    @Provides
    @DefaultRetrofit
    @Singleton
    fun provideRetrofit(okHttpClient: OkHttpClient): Retrofit {
        // 构建Retrofit实例，设置基础URL、客户端和数据转换器
        return Retrofit.Builder()
            .baseUrl(Constants.BASE_URL_TEST)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    /**
     * 提供API服务接口实例
     *
     * @param retrofit 已配置的默认Retrofit实例
     * @return ApiService接口的实现实例
     */
    @Provides
    @Singleton
    fun provideApiService(@DefaultRetrofit retrofit: Retrofit): ApiService {
        return retrofit.create(ApiService::class.java)
    }
}