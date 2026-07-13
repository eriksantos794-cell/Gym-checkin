package com.gymcheckin.app.auth

import android.util.Base64
import com.gymcheckin.app.data.UserDao
import com.gymcheckin.app.data.UserEntity
import java.security.MessageDigest
import java.security.SecureRandom

class AuthRepository(
    private val userDao: UserDao,
    private val sessionManager: SessionManager
) {

    suspend fun register(nome: String, email: String, senha: String): Result<String> {
        val cleanName = nome.trim()
        val cleanEmail = email.trim().lowercase()

        if (cleanName.isBlank() || cleanEmail.isBlank() || senha.isBlank()) {
            return Result.failure(IllegalArgumentException("Preencha todos os campos."))
        }

        if (!cleanEmail.contains("@")) {
            return Result.failure(IllegalArgumentException("Informe um e-mail válido."))
        }

        if (senha.length < 6) {
            return Result.failure(IllegalArgumentException("A senha deve ter pelo menos 6 caracteres."))
        }

        val existing = userDao.findByEmail(cleanEmail)
        if (existing != null) {
            return Result.failure(IllegalArgumentException("Já existe uma conta com este e-mail."))
        }

        val salt = generateSalt()
        val hash = hashPassword(senha, salt)

        val user = UserEntity(
            email = cleanEmail,
            nome = cleanName,
            senhaHash = hash,
            senhaSalt = salt
        )

        userDao.insert(user)
        sessionManager.saveSession(user.email, user.nome)
        return Result.success(user.nome)
    }

    suspend fun login(email: String, senha: String): Result<String> {
        val cleanEmail = email.trim().lowercase()

        if (cleanEmail.isBlank() || senha.isBlank()) {
            return Result.failure(IllegalArgumentException("Informe e-mail e senha."))
        }

        val user = userDao.findByEmail(cleanEmail)
            ?: return Result.failure(IllegalArgumentException("Usuário não encontrado."))

        val hash = hashPassword(senha, user.senhaSalt)
        if (user.senhaHash != hash) {
            return Result.failure(IllegalArgumentException("Senha incorreta."))
        }

        sessionManager.saveSession(user.email, user.nome)
        return Result.success(user.nome)
    }

    suspend fun loginOrRegisterWithGoogle(email: String, nome: String): Result<String> {
        val cleanEmail = email.trim().lowercase()
        if (cleanEmail.isBlank() || !cleanEmail.contains("@")) {
            return Result.failure(IllegalArgumentException("Não foi possível obter um e-mail válido da conta Google."))
        }

        val cleanName = nome.trim().ifBlank { cleanEmail.substringBefore("@") }
        val existing = userDao.findByEmail(cleanEmail)

        if (existing == null) {
            // Usuários vindos do Google não usam senha local; geramos uma
            // aleatória apenas para preencher o campo obrigatório no banco.
            val salt = generateSalt()
            val randomPassword = generateSalt()
            val hash = hashPassword(randomPassword, salt)

            val user = UserEntity(
                email = cleanEmail,
                nome = cleanName,
                senhaHash = hash,
                senhaSalt = salt
            )
            userDao.insert(user)
            sessionManager.saveSession(user.email, user.nome)
            return Result.success(user.nome)
        }

        sessionManager.saveSession(existing.email, existing.nome)
        return Result.success(existing.nome)
    }

    fun logout() {
        sessionManager.clearSession()
    }

    private fun generateSalt(): String {
        val random = SecureRandom()
        val bytes = ByteArray(16)
        random.nextBytes(bytes)
        return Base64.encodeToString(bytes, Base64.NO_WRAP)
    }

    private fun hashPassword(password: String, salt: String): String {
        val digest = MessageDigest.getInstance("SHA-256")
        val input = "$salt:$password".toByteArray(Charsets.UTF_8)
        val hash = digest.digest(input)
        return Base64.encodeToString(hash, Base64.NO_WRAP)
    }
}
