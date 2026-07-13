package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "checkins")
data class CheckinEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val placeId: String,
    val academiaNome: String,
    val endereco: String?,
    val latitude: Double,
    val longitude: Double,
    val distanciaMetros: Float,
    val status: String,
    val origem: String,
    val dayKey: String,
    val detectedAt: Long,
    val suggestedAt: Long?,
    val confirmedAt: Long?,
    val createdAt: Long = System.currentTimeMillis()
) {
    companion object {
        const val STATUS_SUGERIDO = "SUGERIDO"
        const val STATUS_CONFIRMADO = "CONFIRMADO"
        const val STATUS_IGNORADO = "IGNORADO"
        const val ORIGEM_LOCALIZACAO = "LOCALIZACAO"
    }
}
