package com.duo.os.core

import com.duo.os.database.DeviceDao
import com.duo.os.database.DeviceEntity
import kotlinx.coroutines.flow.Flow

/** Source of truth for paired devices (Room). Initial release allows a maximum of 2 devices. */
class DeviceManager(private val dao: DeviceDao) {
    val pairedDevices: Flow<List<DeviceEntity>> = dao.observeAll()

    suspend fun get(id: String): DeviceEntity? = dao.getById(id)
    suspend fun save(device: DeviceEntity) = dao.upsert(device)
    suspend fun remove(id: String) = dao.delete(id)

    companion object { const val MAX_DEVICES = 2 }
}
