package com.gymcheckin.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Perfil único do usuário (id fixo = 1). Guarda dados pessoais e metas que
 * servem de referência (métricas) para o dashboard, como peso-meta e objetivo.
 */
@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey
    val id: Long = 1,
    val idade: Int? = null,
    val genero: String = "Não informado",
    val nivelAtividade: String = "Moderado",
    val objetivoPrincipal: String = "Saúde geral",
    val pesoMetaKg: Double? = null,
    val profilePhotoUri: String? = null,
    val updatedAt: Long = System.currentTimeMillis()
) {
    companion object {
        const val FIXED_ID = 1L

        val GENEROS = listOf("Feminino", "Masculino", "Outro", "Não informado")
        val NIVEIS_ATIVIDADE = listOf("Sedentário", "Leve", "Moderado", "Intenso")
        val OBJETIVOS = listOf("Emagrecimento", "Ganho de massa", "Condicionamento", "Saúde geral")
    }
}
