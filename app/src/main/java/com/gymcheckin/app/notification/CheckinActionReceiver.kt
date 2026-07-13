package com.gymcheckin.app.notification

import android.app.NotificationManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.gymcheckin.app.data.AppDatabase
import com.gymcheckin.app.data.CheckinEntity
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class CheckinActionReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val eventId = intent.getLongExtra(EXTRA_EVENT_ID, -1L)
        if (eventId <= 0L) return

        val pendingResult = goAsync()

        CoroutineScope(Dispatchers.IO).launch {
            try {
                val dao = AppDatabase.get(context).checkinDao()
                val event = dao.findById(eventId)

                if (event != null) {
                    val newStatus = when (intent.action) {
                        ACTION_CONFIRM -> CheckinEntity.STATUS_CONFIRMADO
                        ACTION_IGNORE -> CheckinEntity.STATUS_IGNORADO
                        else -> event.status
                    }

                    dao.update(
                        event.copy(
                            status = newStatus,
                            confirmedAt = if (newStatus == CheckinEntity.STATUS_CONFIRMADO) {
                                System.currentTimeMillis()
                            } else {
                                null
                            }
                        )
                    )
                }

                val manager = context.getSystemService(NotificationManager::class.java)
                manager.cancel((eventId % Int.MAX_VALUE).toInt())
            } finally {
                pendingResult.finish()
            }
        }
    }

    companion object {
        const val ACTION_CONFIRM = "com.gymcheckin.app.ACTION_CONFIRM"
        const val ACTION_IGNORE = "com.gymcheckin.app.ACTION_IGNORE"
        const val EXTRA_EVENT_ID = "extra_event_id"
    }
}
