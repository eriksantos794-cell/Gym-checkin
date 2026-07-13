package com.gymcheckin.app.util

import android.content.Context

/**
 * Preferências do app (não relacionadas à sessão do usuário), usadas pela
 * tela de Configurações: notificações, lembretes de check-in, monitoramento
 * automático ao abrir o app e unidade de medida.
 */
class AppSettingsManager(context: Context) {

    private val prefs = context.getSharedPreferences("gym_checkin_settings", Context.MODE_PRIVATE)

    fun isNotificationsEnabled(): Boolean = prefs.getBoolean(KEY_NOTIFICATIONS, true)
    fun setNotificationsEnabled(value: Boolean) {
        prefs.edit().putBoolean(KEY_NOTIFICATIONS, value).apply()
    }

    fun isCheckinRemindersEnabled(): Boolean = prefs.getBoolean(KEY_REMINDERS, true)
    fun setCheckinRemindersEnabled(value: Boolean) {
        prefs.edit().putBoolean(KEY_REMINDERS, value).apply()
    }

    fun isAutoMonitoringEnabled(): Boolean = prefs.getBoolean(KEY_AUTO_MONITORING, true)
    fun setAutoMonitoringEnabled(value: Boolean) {
        prefs.edit().putBoolean(KEY_AUTO_MONITORING, value).apply()
    }

    /** "kg" ou "lb" */
    fun getWeightUnit(): String = prefs.getString(KEY_WEIGHT_UNIT, "kg") ?: "kg"
    fun setWeightUnit(value: String) {
        prefs.edit().putString(KEY_WEIGHT_UNIT, value).apply()
    }

    fun isOnboardingCompleted(): Boolean = prefs.getBoolean(KEY_ONBOARDING_DONE, false)
    fun setOnboardingCompleted() {
        prefs.edit().putBoolean(KEY_ONBOARDING_DONE, true).apply()
    }

    companion object {
        private const val KEY_NOTIFICATIONS = "notifications_enabled"
        private const val KEY_REMINDERS = "checkin_reminders_enabled"
        private const val KEY_AUTO_MONITORING = "auto_monitoring_enabled"
        private const val KEY_WEIGHT_UNIT = "weight_unit"
        private const val KEY_ONBOARDING_DONE = "onboarding_completed"
    }
}
