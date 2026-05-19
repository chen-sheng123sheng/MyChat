package com.example.client.common.base

/**
 * 状态归约器接口，用于定义如何将意图(Intent)应用到当前状态(State)上以产生新的状态
 *
 * @param S 状态类型，表示应用的状态数据结构
 * @param I 意图类型，表示触发状态变更的动作或事件
 */
interface BaseReducer<S, I> {
    /**
     * 归约函数，将给定的意图应用到当前状态上，计算并返回新的状态
     *
     * @param state 当前状态对象
     * @param intent 要处理的意图对象
     * @return 应用意图后的新状态对象
     */
    fun reduce(state: S, intent: I): S
}