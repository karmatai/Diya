package com.example.dis.utils

import android.app.Activity
import java.util.Locale

object LanguageUtils {
    fun setLocale(activity: Activity, language: String) {
        val locale = when (language) {
            "བོད་ཡིག" -> Locale("bo") // Tibetan
            "English" -> Locale("en")
            else -> Locale("en")
        }
        Locale.setDefault(locale)
        val resources = activity.resources
        val config = resources.configuration
        config.setLocale(locale)
        resources.updateConfiguration(config, resources.displayMetrics)
        activity.recreate()
    }
}
