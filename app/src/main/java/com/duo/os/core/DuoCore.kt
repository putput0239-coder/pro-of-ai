package com.duo.os.core

import com.duo.os.pairing.DeviceIdentity
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

/**
 * Central coordinator. In Phase 1 it only exposes real state (always Offline, because no
 * networking exists yet). Discovery, sockets and sync plug in here in Phases 2-5.
 */
class DuoCore(
    val identity: DeviceIdentity,
    val deviceManager: DeviceManager,
    val events: EventManager,
) {
    private val _connectionState = MutableStateFlow<ConnectionState>(ConnectionState.Offline)
    val connectionState: StateFlow<ConnectionState> = _connectionState.asStateFlow()

    val pairedDevices = deviceManager.pairedDevices

    /** Called only by the connection layer. */
    internal fun updateConnectionState(state: ConnectionState) {
        _connectionState.value = state
        events.emit(DuoEvent.ConnectionChanged(state))
    }
}
