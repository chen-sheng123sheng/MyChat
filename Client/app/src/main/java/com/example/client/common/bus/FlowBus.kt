package com.example.client.common.bus

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.filterIsInstance
import javax.inject.Inject
import javax.inject.Singleton

/**
 *@description： 替换EventBus事件传递
 */
@Singleton
class FlowBus @Inject constructor(){
        // 使用 extraBufferCapacity 和 DROP_OLDEST 策略防止挂起
        private val _events = MutableSharedFlow<AppEvent>(
            extraBufferCapacity = 64,
            replay = 0 // 默认不重播，防止粘性事件导致重复执行
        )
        val events: SharedFlow<AppEvent> = _events.asSharedFlow()

        fun emit(event: AppEvent) {
            _events.tryEmit(event)
        }

        // 提供便捷的过滤方法
        inline fun <reified T : AppEvent> subscribe(): Flow<T> {
            return events.filterIsInstance<T>()
        }
}