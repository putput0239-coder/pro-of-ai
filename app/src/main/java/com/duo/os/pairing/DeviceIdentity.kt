package com.duo.os.pairing

import android.content.Context
import android.os.Build
import androidx.core.content.edit
import java.util.Locale
import java.util.UUID

/**
 * Identity of THIS device. The ID is a random UUID generated once on first launch and
 * persisted. It is not derived from hardware identifiers, so no personal data is read.
 * Cryptographic keys are added in Phase 2 (Android Keystore).
 */
class DeviceIdentity(context: Context) {
    private val prefs = context.getSharedPreferences("duo_identity", Context.MODE_PRIVATE)

    val deviceId: String = prefs.getString(KEY_ID, null) ?: UUID.randomUUID().toString().also {
        prefs.edit { putString(KEY_ID, it) }
    }

    val deviceName: String = run {
        val maker = Build.MANUFACTURER.orEmpty().replaceFirstChar { c -> c.titlecase(Locale.ROOT) }
        val model = Build.MODEL.orEmpty()
        if (model.startsWith(maker, ignoreCase = true)) model else "$maker $model".trim()
    }

    /** Short form for display only. */
    val shortId: String get() = deviceId.take(8).uppercase(Locale.ROOT)

    private companion object { const val KEY_ID = "device_id" }
}
