package com.duo.os.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [DeviceEntity::class, NoteEntity::class, SyncEntity::class],
    version = 1,
    exportSchema = true,
)
abstract class DuoDatabase : RoomDatabase() {
    abstract fun deviceDao(): DeviceDao
    abstract fun noteDao(): NoteDao
    abstract fun syncDao(): SyncDao

    companion object {
        fun build(context: Context): DuoDatabase =
            Room.databaseBuilder(context.applicationContext, DuoDatabase::class.java, "duo.db").build()
    }
}
