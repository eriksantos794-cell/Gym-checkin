package com.gymcheckin.app.notification

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.gymcheckin.app.MainActivity
import com.gymcheckin.app.R

class CheckinNotificationHelper(private val context: Context) {

    fun buildMonitoringNotification(): Notification {
        val openAppIntent = Intent(context, MainActivity::class.java)
        val pending = PendingIntent.getActivity(
            context,
            10,
            openAppIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        return NotificationCompat.Builder(context, CHANNEL_MONITORING)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Gym Check-In monitorando")
            .setContentText("Buscando academias próximas para sugerir check-in.")
            .setOngoing(true)
            .setContentIntent(pending)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
    }

    fun showCheckinSuggestion(eventId: Long, gymName: String) {
        val manager = context.getSystemService(NotificationManager::class.java)

        val confirmIntent = Intent(context, CheckinActionReceiver::class.java).apply {
            action = CheckinActionReceiver.ACTION_CONFIRM
            putExtra(CheckinActionReceiver.EXTRA_EVENT_ID, eventId)
        }

        val ignoreIntent = Intent(context, CheckinActionReceiver::class.java).apply {
            action = CheckinActionReceiver.ACTION_IGNORE
            putExtra(CheckinActionReceiver.EXTRA_EVENT_ID, eventId)
        }

        val confirmPending = PendingIntent.getBroadcast(
            context,
            eventId.toInt() + 1000,
            confirmIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val ignorePending = PendingIntent.getBroadcast(
            context,
            eventId.toInt() + 2000,
            ignoreIntent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val openAppPending = PendingIntent.getActivity(
            context,
            eventId.toInt() + 3000,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )

        val notification = NotificationCompat.Builder(context, CHANNEL_CHECKIN)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Confirmar check-in")
            .setContentText("Você está na $gymName. Deseja registrar?")
            .setStyle(
                NotificationCompat.BigTextStyle()
                    .bigText("Detectamos permanência na $gymName. Deseja registrar esse check-in?")
            )
            .setContentIntent(openAppPending)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .addAction(0, "Confirmar", confirmPending)
            .addAction(0, "Ignorar", ignorePending)
            .build()

        manager.notify((eventId % Int.MAX_VALUE).toInt(), notification)
    }

    companion object {
        const val CHANNEL_MONITORING = "gymcheckin_monitoring"
        const val CHANNEL_CHECKIN = "gymcheckin_checkin"
        const val MONITORING_NOTIFICATION_ID = 101

        fun createChannels(context: Context) {
            if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return

            val manager = context.getSystemService(NotificationManager::class.java)

            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_MONITORING,
                    "Monitoramento",
                    NotificationManager.IMPORTANCE_LOW
                ).apply {
                    description = "Notificação persistente do monitoramento por localização."
                }
            )

            manager.createNotificationChannel(
                NotificationChannel(
                    CHANNEL_CHECKIN,
                    "Confirmação de check-in",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "Perguntas para confirmar check-ins detectados."
                }
            )
        }
    }
}
