package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Exercício cadastrado manualmente pelo usuário no tópico "Treino
 * personalizado" do Perfil, para montar o próprio treino por dia da semana.
 */
@Entity(tableName = "custom_exercises")
data class CustomExerciseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val diaSemana: String,
    val nome: String,
    val series: Int,
    val repeticoes: String,
    val createdAt: Long = System.currentTimeMillis()
) {
    companion object {
        const val QUALQUER_DIA = "Qualquer dia"

        val DIAS_OPCOES = WeeklyWorkoutPlanEntity.DIAS_LABEL + QUALQUER_DIA
    }
}
