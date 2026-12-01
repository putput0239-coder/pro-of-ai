package com.duo.os.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.duo.os.core.DuoCore
import com.duo.os.database.DeviceEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class DashboardViewModel(core: DuoCore) : ViewModel() {
    val connectionState = core.connectionState
    val pairedDevices: StateFlow<List<DeviceEntity>> =
        core.pairedDevices.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
    val localName: String = core.identity.deviceName
    val localShortId: String = core.identity.shortId

    companion object {
        fun factory(core: DuoCore) = viewModelFactory { initializer { DashboardViewModel(core) } }
    }
}
