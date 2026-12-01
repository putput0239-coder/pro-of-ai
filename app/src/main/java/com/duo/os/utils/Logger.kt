package com.duo.os.utils

import android.util.Log

/** Thin wrapper so logging can be redirected or silenced in one place. */
object Logger {
    private const val TAG = "DuoOS"
    fun d(msg: String) { Log.d(TAG, msg) }
    fun i(msg: String) { Log.i(TAG, msg) }
    fun w(msg: String, t: Throwable? = null) { Log.w(TAG, msg, t) }
    fun e(msg: String, t: Throwable? = null) { Log.e(TAG, msg, t) }
}
