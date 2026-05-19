package com.example.client.data.api

/**
 * API响应结果数据类
 *
 * @param code 状态码，用于表示请求处理的结果状态
 * @param msg 消息描述，提供关于处理结果的详细信息
 * @param data 泛型数据载体，包含具体的业务数据，默认为null
 */
data class ApiResult<T>(
    val code: Int,
    val msg: String?,
    val data: T? = null
)

/**
 * 数据获取结果状态密封类，用于表示操作执行的不同结果状态
 * Success状态表示操作成功并携带返回数据
 * Failed状态表示操作失败并携带错误信息
 */
sealed class ResultState<out T> {
    /**
     * 成功状态数据类
     *
     * @param data 泛型数据，包含操作成功的具体返回数据
     */
    data class Success<out T>(val data: T) : ResultState<T>()

    /**
     * 错误状态数据类
     *
     * @param msg 错误消息，描述操作失败的具体原因
     */
    data class Failed(val msg: String) : ResultState<Nothing>()
}