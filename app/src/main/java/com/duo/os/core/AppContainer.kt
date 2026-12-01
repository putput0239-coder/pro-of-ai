package com.duo.os.core

import android.content.Context
import com.duo.os.database.DuoDatabase
import com.duo.os.pairing.DeviceIdentity
import com.duo.os.utils.AppPrefs

/** Manual dependency container (no DI framework: fewer build risks, lower memory). */
class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    val prefs = AppPrefs(appContext)
    val database: DuoDatabase = DuoDatabase.build(appContext)
    val identity = DeviceIdentity(appContext)
    val events = EventManager()
    val deviceManager = DeviceManager(database.deviceDao())
    val core = DuoCore(identity, deviceManager, events)
}
