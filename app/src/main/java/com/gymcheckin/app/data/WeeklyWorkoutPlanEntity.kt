package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Plano de treino semanal configurado pelo usuário no Perfil (id fixo = 1).
 * Cada dia guarda o tipo de treino planejado, usado para comparar com os
 * check-ins realmente realizados nos cards de Cardio e Força do dashboard.
 */
@Entity(tableName = "weekly_workout_plan")
data class WeeklyWorkoutPlanEntity(
    @PrimaryKey
    val id: Long = 1,
    val segunda: String = "Descanso",
    val terca: String = "Descanso",
    val quarta: String = "Descanso",
    val quinta: String = "Descanso",
    val sexta: String = "Descanso",
    val sabado: String = "Descanso",
    val domingo: String = "Descanso",
    val updatedAt: Long = System.currentTimeMillis()
) {
    companion object {
        const val FIXED_ID = 1L

        val TIPOS_TREINO = listOf("Descanso", "Cardio", "Força", "Cardio + Força", "Funcional")

        val DIAS_LABEL = listOf("Segunda", "Terça", "Quarta", "Quinta", "Sexta", "Sábado", "Domingo")

        fun fromOrderedList(days: List<String>): WeeklyWorkoutPlanEntity {
            val safeDays = (days + List(7) { "Descanso" }).take(7)
            return WeeklyWorkoutPlanEntity(
                segunda = safeDays[0],
                terca = safeDays[1],
                quarta = safeDays[2],
                quinta = safeDays[3],
                sexta = safeDays[4],
                sabado = safeDays[5],
                domingo = safeDays[6]
            )
        }
    }

    fun asOrderedList(): List<String> = listOf(segunda, terca, quarta, quinta, sexta, sabado, domingo)
}
