package com.duo.os.database

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query

/** Outbox/inbox record. A unique [eventId] makes duplicate events impossible. */
@Entity(tableName = "sync_events")
data class SyncEntity(
    @PrimaryKey val eventId: String,
    val type: String,
    val payload: String,
    val createdAt: Long,
    val status: String = STATUS_PENDING,
    val retryCount: Int = 0,
) {
    companion object {
        const val STATUS_PENDING = "PENDING"
        const val STATUS_DONE = "DONE"
        const val STATUS_FAILED = "FAILED"
    }
}

@Dao
interface SyncDao {
    /** Returns -1 when the event already exists (duplicate ignored). */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(event: SyncEntity): Long

    @Query("SELECT * FROM sync_events WHERE status = 'PENDING' ORDER BY createdAt ASC")
    suspend fun pending(): List<SyncEntity>

    @Query("UPDATE sync_events SET status = :status, retryCount = retryCount + :retryInc WHERE eventId = :id")
    suspend fun update(id: String, status: String, retryInc: Int)
}
