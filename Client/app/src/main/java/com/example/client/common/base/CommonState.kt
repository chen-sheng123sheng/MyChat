package com.example.client.common.base

/**
 * 通用状态密封类，用于表示各种操作的状态
 *
 *
 * 此密封类定义了三种基本状态：
 * - Idle: 空闲状态，表示没有进行任何操作
 * - Loading: 加载状态，表示正在进行某个操作
 * - Error: 错误状态，表示操作失败并包含错误信息
 * - Success: 成功状态，表示操作成功并返回数据
 */
sealed class CommonState<out T> {
    /**
     * 空闲状态对象
     * 表示系统或组件当前处于空闲状态，没有进行任何操作
     */
    object Idle : CommonState<Nothing>()

    /**
     * 加载状态对象
     * 表示系统或组件当前正在执行某个操作，处于加载过程中
     */
    object Loading : CommonState<Nothing>()

    /**
     * 错误状态数据类
     * 表示操作失败的状态，包含可选的错误信息
     *
     * @param errorMessage 错误信息字符串，可为空
     */
    data class Error(val errorMessage: String? = null) : CommonState<Nothing>()

    /**
     * 成功状态数据类
     * 表示操作成功的状态，包含操作成功返回的数据
     *
     * @param data 泛型数据，表示操作成功返回的数据
     */
    data class Success<T>(val data: T?) : CommonState<T>()
}