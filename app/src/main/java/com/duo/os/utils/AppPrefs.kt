package com.duo.os.utils

import android.content.Context
import androidx.core.content.edit

/** Non-sensitive UI preferences. Secrets and keys never go here (see security/ in Phase 2). */
class AppPrefs(context: Context) {
    private val prefs = context.getSharedPreferences("duo_prefs", Context.MODE_PRIVATE)

    var onboardingDone: Boolean
        get() = prefs.getBoolean(KEY_ONBOARDING, false)
        set(value) = prefs.edit { putBoolean(KEY_ONBOARDING, value) }

    private companion object { const val KEY_ONBOARDING = "onboarding_done" }
}
