package com.gymcheckin.app

import android.Manifest
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.gymcheckin.app.auth.AuthRepository
import com.gymcheckin.app.auth.BiometricAuthHelper
import com.gymcheckin.app.auth.GoogleSignInHelper
import com.gymcheckin.app.auth.SessionManager
import com.gymcheckin.app.data.AppDatabase
import com.gymcheckin.app.data.BodyMetricEntity
import com.gymcheckin.app.data.CheckinEntity
import com.gymcheckin.app.data.FitnessGoalEntity
import com.gymcheckin.app.data.DailyWorkoutEntity
import com.gymcheckin.app.data.CustomExerciseEntity
import com.gymcheckin.app.data.NutritionScanEntity
import com.gymcheckin.app.data.UserProfileEntity
import com.gymcheckin.app.data.WeeklyWorkoutPlanEntity
import com.gymcheckin.app.location.GymMonitoringService
import com.gymcheckin.app.ui.AuthScreen
import com.gymcheckin.app.ui.HomeScreen
import com.gymcheckin.app.ui.OnboardingWizard
import com.gymcheckin.app.ui.RegisterScreen
import com.gymcheckin.app.ui.SplashScreen
import com.gymcheckin.app.util.AppSettingsManager
import com.gymcheckin.app.util.PermissionUtils
import kotlinx.coroutines.launch
import java.time.LocalDate

class MainActivity : FragmentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = AppDatabase.get(this)
        val sessionManager = SessionManager(this)
        val authRepository = AuthRepository(database.userDao(), sessionManager)
        val biometricHelper = BiometricAuthHelper(this)
        val googleSignInHelper = GoogleSignInHelper(this)
        val settingsManager = AppSettingsManager(this)

        setContent {
            val scope = rememberCoroutineScope()

            val checkins by database.checkinDao().observeAll()
                .collectAsStateWithLifecycle(initialValue = emptyList())

            val bodyMetrics by database.bodyMetricDao().observeAll()
                .collectAsStateWithLifecycle(initialValue = emptyList())

            val fitnessGoal by database.fitnessGoalDao().observeLatest()
                .collectAsStateWithLifecycle(initialValue = null)

            val userProfile by database.userProfileDao().observeProfile()
                .collectAsStateWithLifecycle(initialValue = null)

            val weeklyWorkoutPlan by database.weeklyWorkoutPlanDao().observePlan()
                .collectAsStateWithLifecycle(initialValue = null)

            val dailyWorkouts by database.dailyWorkoutDao().observeAll()
                .collectAsStateWithLifecycle(initialValue = emptyList())

            val customExercises by database.customExerciseDao().observeAll()
                .collectAsStateWithLifecycle(initialValue = emptyList())

            val nutritionScans by database.nutritionScanDao().observeAll()
                .collectAsStateWithLifecycle(initialValue = emptyList())

            var showSplash by remember { mutableStateOf(true) }
            var isLoggedIn by remember { mutableStateOf(sessionManager.isLoggedIn()) }
            var showOnboarding by remember { mutableStateOf(!settingsManager.isOnboardingCompleted()) }
            var monitoringEnabled by remember { mutableStateOf(false) }
            var message by remember { mutableStateOf<String?>(null) }
            var nomeUsuario by remember { mutableStateOf(sessionManager.getNome() ?: "Usuário") }
            var permissionRefresh by remember { mutableIntStateOf(0) }
            var showRegisterScreen by remember { mutableStateOf(false) }

            // Preferências do app (tela de Configurações), mantidas em estado
            // para refletir mudanças imediatamente na interface.
            var notificationsEnabled by remember { mutableStateOf(settingsManager.isNotificationsEnabled()) }
            var checkinRemindersEnabled by remember { mutableStateOf(settingsManager.isCheckinRemindersEnabled()) }
            var autoMonitoringEnabled by remember { mutableStateOf(settingsManager.isAutoMonitoringEnabled()) }
            var weightUnit by remember { mutableStateOf(settingsManager.getWeightUnit()) }

            val permissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestMultiplePermissions()
            ) {
                permissionRefresh++
            }

            val permissionsOk = PermissionUtils.hasRequiredPermissions(this)
            val apiKeyConfigured = BuildConfig.PLACES_API_KEY != "DEFAULT_API_KEY"

            // Solicita as permissões necessárias assim que o app é aberto
            // (logo após a splash), sem esperar o usuário tocar em um botão.
            LaunchedEffect(showSplash) {
                permissionRefresh
                if (!showSplash && !PermissionUtils.hasRequiredPermissions(this@MainActivity)) {
                    permissionLauncher.launch(requiredPermissions())
                }
            }

            fun startMonitoring() {
                val intent = Intent(this, GymMonitoringService::class.java)
                ContextCompat.startForegroundService(this, intent)
                monitoringEnabled = true
            }

            fun stopMonitoring() {
                stopService(Intent(this, GymMonitoringService::class.java))
                monitoringEnabled = false
            }

            // Inicia o monitoramento automaticamente (sem exigir um botão no
            // dashboard) assim que o usuário estiver logado, com permissões
            // concedidas, API configurada e a opção de monitoramento
            // automático ativa em Ajustes.
            LaunchedEffect(isLoggedIn, permissionsOk, apiKeyConfigured, autoMonitoringEnabled, monitoringEnabled) {
                if (isLoggedIn && permissionsOk && apiKeyConfigured && autoMonitoringEnabled && !monitoringEnabled) {
                    startMonitoring()
                }
            }

            fun saveMetric(height: Double, weight: Double) {
                val bmi = weight / (height * height)
                val category = when {
                    bmi < 18.5 -> "Abaixo do peso"
                    bmi < 25.0 -> "Peso normal"
                    bmi < 30.0 -> "Sobrepeso"
                    bmi < 35.0 -> "Obesidade grau I"
                    bmi < 40.0 -> "Obesidade grau II"
                    else -> "Obesidade grau III"
                }

                scope.launch {
                    database.bodyMetricDao().insert(
                        BodyMetricEntity(
                            heightMeters = height,
                            weightKg = weight,
                            bmi = bmi,
                            category = category
                        )
                    )
                    message = "IMC salvo com sucesso."
                }
            }

            fun saveGoal(monthlyGoal: Int, weeklyGoal: Int, dailyWaterGoalMl: Int?) {
                scope.launch {
                    database.fitnessGoalDao().insert(
                        FitnessGoalEntity(
                            monthlyCheckinGoal = monthlyGoal,
                            weeklyCheckinGoal = weeklyGoal,
                            dailyWaterGoalMl = dailyWaterGoalMl
                        )
                    )
                    message = "Metas atualizadas."
                }
            }

            fun saveProfile(
                idade: Int?,
                genero: String,
                nivelAtividade: String,
                objetivoPrincipal: String,
                pesoMetaKg: Double?,
                profilePhotoUri: String?
            ) {
                scope.launch {
                    database.userProfileDao().upsert(
                        UserProfileEntity(
                            idade = idade,
                            genero = genero,
                            nivelAtividade = nivelAtividade,
                            objetivoPrincipal = objetivoPrincipal,
                            pesoMetaKg = pesoMetaKg,
                            profilePhotoUri = profilePhotoUri
                        )
                    )
                    message = "Perfil atualizado com sucesso."
                }
            }

            fun saveWeeklyPlan(plan: WeeklyWorkoutPlanEntity) {
                scope.launch {
                    database.weeklyWorkoutPlanDao().upsert(plan)
                    message = "Treino da semana atualizado."
                }
            }

            fun saveDailyWorkout(dailyWorkout: DailyWorkoutEntity) {
                scope.launch {
                    database.dailyWorkoutDao().upsert(dailyWorkout)
                    message = "Registro diário atualizado."
                }
            }

            fun toggleManualCheckin(dateKey: String, marcar: Boolean) {
                scope.launch {
                    val existing = database.checkinDao().latestConfirmedForDay(dateKey)
                    if (marcar) {
                        if (existing == null) {
                            val now = System.currentTimeMillis()
                            database.checkinDao().insert(
                                CheckinEntity(
                                    placeId = "MANUAL",
                                    academiaNome = "Check-in manual",
                                    endereco = null,
                                    latitude = 0.0,
                                    longitude = 0.0,
                                    distanciaMetros = 0f,
                                    status = CheckinEntity.STATUS_CONFIRMADO,
                                    origem = "MANUAL",
                                    dayKey = dateKey,
                                    detectedAt = now,
                                    suggestedAt = null,
                                    confirmedAt = now
                                )
                            )
                            message = "Check-in do dia registrado."
                        }
                    } else {
                        if (existing != null && existing.origem == "MANUAL") {
                            database.checkinDao().delete(existing)
                            message = "Check-in manual removido."
                        }
                    }
                }
            }

            fun addCustomExercise(dia: String, nome: String, series: Int, repeticoes: String) {
                scope.launch {
                    database.customExerciseDao().insert(
                        CustomExerciseEntity(
                            diaSemana = dia,
                            nome = nome,
                            series = series,
                            repeticoes = repeticoes
                        )
                    )
                }
            }

            fun removeCustomExercise(exercise: CustomExerciseEntity) {
                scope.launch {
                    database.customExerciseDao().delete(exercise)
                }
            }

            fun saveNutritionScan(photoUri: String, carbsPer100g: Double, productName: String?) {
                scope.launch {
                    database.nutritionScanDao().insert(
                        NutritionScanEntity(
                            dateKey = LocalDate.now().toString(),
                            photoUri = photoUri,
                            carbsPer100g = carbsPer100g,
                            classification = NutritionScanEntity.classify(carbsPer100g),
                            productName = productName?.takeIf { it.isNotBlank() }
                        )
                    )
                    message = "Item salvo no histórico de nutrição."
                }
            }

            fun deleteNutritionScan(scan: NutritionScanEntity) {
                scope.launch {
                    database.nutritionScanDao().delete(scan)
                }
            }

            if (showSplash) {
                SplashScreen(
                    onFinish = {
                        showSplash = false
                    }
                )
            } else if (!isLoggedIn) {
                if (showRegisterScreen) {
                    RegisterScreen(
                        message = message,
                        onRegister = { nome, email, senha ->
                            scope.launch {
                                val result = authRepository.register(nome, email, senha)
                                result.onSuccess { userName ->
                                    nomeUsuario = userName
                                    isLoggedIn = true
                                    showRegisterScreen = false
                                    message = "Cadastro realizado com sucesso."
                                }.onFailure {
                                    message = it.message
                                }
                            }
                        },
                        onBack = {
                            showRegisterScreen = false
                            message = null
                        }
                    )
                } else {
                    AuthScreen(
                        message = message,
                        biometricAvailable = biometricHelper.isAvailable(),
                        hasSavedUser = sessionManager.hasSavedUser(),
                        onLogin = { email, senha ->
                            scope.launch {
                                val result = authRepository.login(email, senha)
                                result.onSuccess { nome ->
                                    nomeUsuario = nome
                                    isLoggedIn = true
                                    message = "Login realizado com sucesso."
                                }.onFailure {
                                    message = it.message
                                }
                            }
                        },
                        onOpenRegister = {
                            showRegisterScreen = true
                            message = null
                        },
                        onBiometricLogin = {
                            biometricHelper.authenticate(
                                onSuccess = {
                                    isLoggedIn = true
                                    nomeUsuario = sessionManager.getNome() ?: "Usuário"
                                    message = "Acesso liberado com biometria."
                                },
                                onError = { error ->
                                    message = error
                                }
                            )
                        },
                        onGoogleLogin = {
                            scope.launch {
                                val webClientId = getString(R.string.default_web_client_id)
                                val result = googleSignInHelper.signIn(webClientId)
                                result.onSuccess { (email, nome) ->
                                    val authResult = authRepository.loginOrRegisterWithGoogle(email, nome)
                                    authResult.onSuccess { userName ->
                                        nomeUsuario = userName
                                        isLoggedIn = true
                                        message = "Login com Google realizado com sucesso."
                                    }.onFailure {
                                        message = it.message
                                    }
                                }.onFailure {
                                    message = "Não foi possível entrar com o Google: ${it.message}"
                                }
                            }
                        },
                        onForgotPassword = { recoveryEmail ->
                            message = if (recoveryEmail.isBlank()) {
                                "Informe um e-mail válido para recuperar a senha."
                            } else {
                                "Se $recoveryEmail estiver cadastrado, enviaremos um link de recuperação."
                            }
                        }
                    )
                }
            } else if (showOnboarding) {
                OnboardingWizard(
                    onComplete = { result ->
                        if (result.alturaMetros != null && result.pesoKg != null && result.alturaMetros > 0 && result.pesoKg > 0) {
                            saveMetric(result.alturaMetros, result.pesoKg)
                        }
                        saveProfile(result.idade, result.genero, result.nivelAtividade, result.objetivoPrincipal, null, null)
                        settingsManager.setOnboardingCompleted()
                        showOnboarding = false
                    },
                    onSkip = {
                        settingsManager.setOnboardingCompleted()
                        showOnboarding = false
                    }
                )
            } else {
                permissionRefresh

                HomeScreen(
                    nomeUsuario = nomeUsuario,
                    checkins = checkins,
                    bodyMetrics = bodyMetrics,
                    fitnessGoal = fitnessGoal,
                    userProfile = userProfile,
                    weeklyWorkoutPlan = weeklyWorkoutPlan,
                    dailyWorkouts = dailyWorkouts,
                    customExercises = customExercises,
                    nutritionScans = nutritionScans,
                    monitoringEnabled = monitoringEnabled,
                    onLogout = {
                        stopMonitoring()
                        authRepository.logout()
                        isLoggedIn = false
                        showRegisterScreen = false
                        nomeUsuario = "Usuário"
                        message = "Sessão encerrada."
                    },
                    onSaveMetric = { h, w -> saveMetric(h, w) },
                    onSaveGoal = { monthly, weekly, dailyWaterGoalMl -> saveGoal(monthly, weekly, dailyWaterGoalMl) },
                    onSaveProfile = { idade, genero, nivel, objetivo, pesoMeta, photoUri ->
                        saveProfile(idade, genero, nivel, objetivo, pesoMeta, photoUri)
                    },
                    onSaveWeeklyPlan = { plan -> saveWeeklyPlan(plan) },
                    onSaveDailyWorkout = { dailyWorkout -> saveDailyWorkout(dailyWorkout) },
                    onToggleManualCheckin = { dateKey, marcar -> toggleManualCheckin(dateKey, marcar) },
                    onAddCustomExercise = { dia, nome, series, reps -> addCustomExercise(dia, nome, series, reps) },
                    onRemoveCustomExercise = { exercise -> removeCustomExercise(exercise) },
                    onSaveNutritionScan = { photoUri, carbs, productName -> saveNutritionScan(photoUri, carbs, productName) },
                    onDeleteNutritionScan = { scan -> deleteNutritionScan(scan) },
                    permissionsGranted = permissionsOk,
                    onRequestPermissions = { permissionLauncher.launch(requiredPermissions()) },
                    notificationsEnabled = notificationsEnabled,
                    onToggleNotifications = {
                        notificationsEnabled = it
                        settingsManager.setNotificationsEnabled(it)
                    },
                    checkinRemindersEnabled = checkinRemindersEnabled,
                    onToggleCheckinReminders = {
                        checkinRemindersEnabled = it
                        settingsManager.setCheckinRemindersEnabled(it)
                    },
                    autoMonitoringEnabled = autoMonitoringEnabled,
                    onToggleAutoMonitoring = {
                        autoMonitoringEnabled = it
                        settingsManager.setAutoMonitoringEnabled(it)
                    },
                    weightUnit = weightUnit,
                    onChangeWeightUnit = {
                        weightUnit = it
                        settingsManager.setWeightUnit(it)
                    },
                    onDeleteAllData = {
                        scope.launch {
                            stopMonitoring()
                            database.clearAllTables()
                            authRepository.logout()
                            isLoggedIn = false
                            showRegisterScreen = false
                            nomeUsuario = "Usuário"
                            message = "Todos os dados foram apagados."
                        }
                    }
                )
            }
        }
    }

    private fun requiredPermissions(): Array<String> {
        val permissions = mutableListOf(
            Manifest.permission.ACCESS_FINE_LOCATION,
            Manifest.permission.ACCESS_COARSE_LOCATION
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            permissions.add(Manifest.permission.POST_NOTIFICATIONS)
        }

        return permissions.toTypedArray()
    }
}
