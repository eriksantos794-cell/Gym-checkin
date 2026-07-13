package com.gymcheckin.app.util

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter

object DateKeys {
    private val zoneId: ZoneId = ZoneId.systemDefault()

    fun today(): String = LocalDate.now(zoneId).toString()

    fun formatDateTime(timestamp: Long): String {
        return Instant.ofEpochMilli(timestamp)
            .atZone(zoneId)
            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
    }
}
