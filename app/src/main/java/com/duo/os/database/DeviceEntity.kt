package com.duo.os.database

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

/** A paired remote device. Secrets are NOT stored here (Phase 2: Keystore-backed storage). */
@Entity(tableName = "devices")
data class DeviceEntity(
    @PrimaryKey val id: String,
    val name: String,
    val certFingerprint: String,
    val lastHost: String? = null,
    val lastPort: Int? = null,
    val pairedAt: Long,
    val lastConnectedAt: Long? = null,
)

@Dao
interface DeviceDao {
    @Query("SELECT * FROM devices ORDER BY pairedAt DESC")
    fun observeAll(): Flow<List<DeviceEntity>>

    @Query("SELECT * FROM devices WHERE id = :id")
    suspend fun getById(id: String): DeviceEntity?

    @Upsert
    suspend fun upsert(device: DeviceEntity)

    @Query("DELETE FROM devices WHERE id = :id")
    suspend fun delete(id: String)
}
