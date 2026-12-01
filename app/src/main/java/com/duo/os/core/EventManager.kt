package com.duo.os.core

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow

/** Internal events routed between modules. Extended in later phases. */
sealed interface DuoEvent {
    data class ConnectionChanged(val state: ConnectionState) : DuoEvent
    data class DevicePaired(val deviceId: String) : DuoEvent
    data class DeviceUnpaired(val deviceId: String) : DuoEvent
}

class EventManager {
    private val _events = MutableSharedFlow<DuoEvent>(extraBufferCapacity = 64)
    val events: SharedFlow<DuoEvent> = _events.asSharedFlow()

    fun emit(event: DuoEvent): Boolean = _events.tryEmit(event)
}
