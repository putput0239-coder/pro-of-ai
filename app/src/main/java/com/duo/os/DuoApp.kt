package com.duo.os

import android.app.Application
import com.duo.os.core.AppContainer

class DuoApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
