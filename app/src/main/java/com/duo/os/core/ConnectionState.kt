package com.duo.os.core

/** Real connection state. Only the networking layer (Phase 2+) may move it away from Offline. */
sealed interface ConnectionState {
    data object Offline : ConnectionState
    data class Connecting(val deviceId: String) : ConnectionState
    data class Online(val deviceId: String) : ConnectionState
    data class Error(val reason: String) : ConnectionState
}
