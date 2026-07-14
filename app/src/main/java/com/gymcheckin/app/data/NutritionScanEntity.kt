package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Registro de uma leitura de rótulo de embalagem (foto + carboidratos por
 * 100g) feita pelo usuário na aba "Nutrição", usado para montar o histórico
 * diário de itens escaneados.
 */
@Entity(tableName = "nutrition_scans")
data class NutritionScanEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val dateKey: String,
    val photoUri: String,
    val carbsPer100g: Double,
    val classification: String,
    val productName: String?,
    val createdAt: Long = System.currentTimeMillis()
) {
    companion object {
        const val CLASSIFICACAO_BAIXO = "Baixo teor de carboidratos"
        const val CLASSIFICACAO_MODERADO = "Moderado em carboidratos"
        const val CLASSIFICACAO_ALTO = "Alto teor de carboidratos"

        /** Classificação padrão por 100g: <15g baixo, 15-30g moderado, >30g alto. */
        fun classify(carbsPer100g: Double): String = when {
            carbsPer100g < 15.0 -> CLASSIFICACAO_BAIXO
            carbsPer100g <= 30.0 -> CLASSIFICACAO_MODERADO
            else -> CLASSIFICACAO_ALTO
        }
    }
}
