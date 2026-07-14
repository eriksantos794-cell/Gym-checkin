package com.gymcheckin.app.ui

import android.Manifest
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat

import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.Assessment
import androidx.compose.material.icons.filled.MonitorWeight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.ArrowForward
import androidx.compose.material.icons.outlined.Assessment
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Cake
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.Delete
import androidx.compose.material.icons.outlined.DirectionsRun
import androidx.compose.material.icons.outlined.DirectionsBike
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material.icons.outlined.FitnessCenter
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.Fastfood
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LocalDrink
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material.icons.outlined.DeleteForever
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.WarningAmber
import androidx.compose.material.icons.outlined.MonitorWeight
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.PhotoCamera
import androidx.compose.material.icons.outlined.PhotoLibrary
import androidx.compose.material.icons.outlined.Remove
import androidx.compose.material.icons.outlined.RemoveCircleOutline
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Tune
import androidx.compose.material.icons.outlined.TrackChanges
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.TableChart
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material.icons.outlined.ViewWeek
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.gymcheckin.app.data.BodyMetricEntity
import com.gymcheckin.app.data.CheckinEntity
import com.gymcheckin.app.data.DailyWorkoutEntity
import com.gymcheckin.app.data.CustomExerciseEntity
import com.gymcheckin.app.data.NutritionScanEntity
import com.gymcheckin.app.data.FitnessGoalEntity
import com.gymcheckin.app.data.UserProfileEntity
import com.gymcheckin.app.data.WeeklyWorkoutPlanEntity
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import com.gymcheckin.app.network.MotivationalQuoteRepository
import com.gymcheckin.app.ui.theme.AppColors
import com.gymcheckin.app.util.DateKeys
import com.gymcheckin.app.util.CameraFileUtils
import java.time.LocalDate
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.coroutines.tasks.await
import kotlin.math.ceil

private enum class HomeTab(val label: String) {
    DASHBOARD("Início"),
    CALENDARIO("Calendário"),
    IMC("IMC"),
    RELATORIOS("Relatórios"),
    NUTRICAO("Nutrição"),
    PERFIL("Perfil"),
    CONFIG("Ajustes")
}

private data class WorkoutDayRow(
    val date: LocalDate,
    val label: String,
    val configuredType: String,
    val done: Boolean,
    val highlighted: Boolean
)

private data class BestWeek(
    val start: LocalDate,
    val end: LocalDate,
    val total: Int,
    val values: List<Int>
)

@Composable
fun HomeScreen(
    nomeUsuario: String,
    checkins: List<CheckinEntity>,
    bodyMetrics: List<BodyMetricEntity>,
    fitnessGoal: FitnessGoalEntity?,
    userProfile: UserProfileEntity?,
    weeklyWorkoutPlan: WeeklyWorkoutPlanEntity?,
    dailyWorkouts: List<DailyWorkoutEntity>,
    customExercises: List<CustomExerciseEntity>,
    nutritionScans: List<NutritionScanEntity>,
    monitoringEnabled: Boolean,
    onLogout: () -> Unit,
    onSaveMetric: (Double, Double) -> Unit,
    onSaveGoal: (Int, Int, Int?) -> Unit,
    onSaveProfile: (Int?, String, String, String, Double?, String?) -> Unit,
    onSaveWeeklyPlan: (WeeklyWorkoutPlanEntity) -> Unit,
    onSaveDailyWorkout: (DailyWorkoutEntity) -> Unit,
    onToggleManualCheckin: (String, Boolean) -> Unit,
    onAddCustomExercise: (String, String, Int, String) -> Unit,
    onRemoveCustomExercise: (CustomExerciseEntity) -> Unit,
    onSaveNutritionScan: (String, Double, String?) -> Unit,
    onDeleteNutritionScan: (NutritionScanEntity) -> Unit,
    permissionsGranted: Boolean,
    onRequestPermissions: () -> Unit,
    notificationsEnabled: Boolean,
    onToggleNotifications: (Boolean) -> Unit,
    checkinRemindersEnabled: Boolean,
    onToggleCheckinReminders: (Boolean) -> Unit,
    autoMonitoringEnabled: Boolean,
    onToggleAutoMonitoring: (Boolean) -> Unit,
    weightUnit: String,
    onChangeWeightUnit: (String) -> Unit,
    onDeleteAllData: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(HomeTab.DASHBOARD) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = AppColors.VioletDeep,
            secondary = AppColors.Teal,
            tertiary = AppColors.Blue,
            background = AppColors.BgTop,
            surface = AppColors.Glass,
            onSurface = AppColors.TextPrimary,
            onBackground = AppColors.TextPrimary
        )
    ) {
        Surface(modifier = Modifier.fillMaxSize(), color = AppColors.BgTop) {
            Scaffold(
                containerColor = Color.Transparent,
                bottomBar = {
                    BottomNav(selectedTab = selectedTab, onSelect = { selectedTab = it })
                }
            ) { padding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(AppColors.backgroundGradient)
                        .padding(padding)
                        .padding(horizontal = 14.dp, vertical = 12.dp)
                ) {
                    when (selectedTab) {
                        HomeTab.DASHBOARD -> DashboardTab(
                            checkins = checkins,
                            bodyMetrics = bodyMetrics,
                            fitnessGoal = fitnessGoal,
                            userProfile = userProfile,
                            weeklyWorkoutPlan = weeklyWorkoutPlan,
                            dailyWorkouts = dailyWorkouts,
                            customExercises = customExercises,
                            onSaveDailyWorkout = onSaveDailyWorkout,
                            onNavigateToImc = { selectedTab = HomeTab.IMC },
                            onNavigateToProfile = { selectedTab = HomeTab.PERFIL }
                        )

                        HomeTab.CALENDARIO -> CalendarTab(
                            checkins = checkins,
                            weeklyWorkoutPlan = weeklyWorkoutPlan,
                            dailyWorkouts = dailyWorkouts,
                            customExercises = customExercises,
                            onSaveDailyWorkout = onSaveDailyWorkout,
                            onToggleManualCheckin = onToggleManualCheckin
                        )

                        HomeTab.IMC -> ImcTab(bodyMetrics = bodyMetrics, userProfile = userProfile, onSaveMetric = onSaveMetric)

                        HomeTab.RELATORIOS -> ReportsTab()

                        HomeTab.NUTRICAO -> NutritionTab(
                            nutritionScans = nutritionScans,
                            onSaveNutritionScan = onSaveNutritionScan,
                            onDeleteNutritionScan = onDeleteNutritionScan
                        )

                        HomeTab.PERFIL -> ProfileTab(
                            nomeUsuario = nomeUsuario,
                            userProfile = userProfile,
                            fitnessGoal = fitnessGoal,
                            weeklyWorkoutPlan = weeklyWorkoutPlan,
                            latestMetric = bodyMetrics.firstOrNull(),
                            customExercises = customExercises,
                            onSaveProfile = onSaveProfile,
                            onSaveGoal = onSaveGoal,
                            onSaveWeeklyPlan = onSaveWeeklyPlan,
                            onAddCustomExercise = onAddCustomExercise,
                            onRemoveCustomExercise = onRemoveCustomExercise
                        )

                        HomeTab.CONFIG -> ConfigTab(
                            permissionsGranted = permissionsGranted,
                            onRequestPermissions = onRequestPermissions,
                            notificationsEnabled = notificationsEnabled,
                            onToggleNotifications = onToggleNotifications,
                            checkinRemindersEnabled = checkinRemindersEnabled,
                            onToggleCheckinReminders = onToggleCheckinReminders,
                            autoMonitoringEnabled = autoMonitoringEnabled,
                            onToggleAutoMonitoring = onToggleAutoMonitoring,
                            weightUnit = weightUnit,
                            onChangeWeightUnit = onChangeWeightUnit,
                            monitoringEnabled = monitoringEnabled,
                            onLogout = onLogout,
                            onDeleteAllData = onDeleteAllData
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun BottomNav(selectedTab: HomeTab, onSelect: (HomeTab) -> Unit) {
    NavigationBar(
        modifier = Modifier.navigationBarsPadding().height(72.dp),
        containerColor = AppColors.NavBg,
        tonalElevation = 0.dp
    ) {
        val itemColors = NavigationBarItemDefaults.colors(
            selectedIconColor = Color.White,
            selectedTextColor = AppColors.VioletDeep,
            unselectedIconColor = AppColors.TextMuted,
            unselectedTextColor = AppColors.TextMuted,
            indicatorColor = Color.Transparent
        )

        NavigationBarItem(
            selected = selectedTab == HomeTab.DASHBOARD,
            onClick = { onSelect(HomeTab.DASHBOARD) },
            icon = {
                NavIconBadge(
                    icon = if (selectedTab == HomeTab.DASHBOARD) Icons.Filled.Insights else Icons.Outlined.Insights,
                    gradient = AppColors.navGradientHome,
                    selected = selectedTab == HomeTab.DASHBOARD
                )
            },
            label = { NavLabel("Início") },
            colors = itemColors
        )
        NavigationBarItem(
            selected = selectedTab == HomeTab.CALENDARIO,
            onClick = { onSelect(HomeTab.CALENDARIO) },
            icon = {
                NavIconBadge(
                    icon = if (selectedTab == HomeTab.CALENDARIO) Icons.Filled.CalendarMonth else Icons.Outlined.CalendarMonth,
                    gradient = AppColors.navGradientCalendar,
                    selected = selectedTab == HomeTab.CALENDARIO
                )
            },
            label = { NavLabel("Calendário") },
            colors = itemColors
        )
        NavigationBarItem(
            selected = selectedTab == HomeTab.IMC,
            onClick = { onSelect(HomeTab.IMC) },
            icon = {
                NavIconBadge(
                    icon = if (selectedTab == HomeTab.IMC) Icons.Filled.MonitorWeight else Icons.Outlined.MonitorWeight,
                    gradient = AppColors.navGradientImc,
                    selected = selectedTab == HomeTab.IMC
                )
            },
            label = { NavLabel("IMC") },
            colors = itemColors
        )
        NavigationBarItem(
            selected = selectedTab == HomeTab.RELATORIOS,
            onClick = { onSelect(HomeTab.RELATORIOS) },
            icon = {
                NavIconBadge(
                    icon = if (selectedTab == HomeTab.RELATORIOS) Icons.Filled.Assessment else Icons.Outlined.Assessment,
                    gradient = AppColors.navGradientReports,
                    selected = selectedTab == HomeTab.RELATORIOS
                )
            },
            label = { NavLabel("Relatórios") },
            colors = itemColors
        )
        NavigationBarItem(
            selected = selectedTab == HomeTab.NUTRICAO,
            onClick = { onSelect(HomeTab.NUTRICAO) },
            icon = {
                NavIconBadge(
                    icon = if (selectedTab == HomeTab.NUTRICAO) Icons.Filled.Fastfood else Icons.Outlined.Fastfood,
                    gradient = AppColors.navGradientNutrition,
                    selected = selectedTab == HomeTab.NUTRICAO
                )
            },
            label = { NavLabel("Nutrição") },
            colors = itemColors
        )
        NavigationBarItem(
            selected = selectedTab == HomeTab.PERFIL,
            onClick = { onSelect(HomeTab.PERFIL) },
            icon = {
                NavIconBadge(
                    icon = if (selectedTab == HomeTab.PERFIL) Icons.Filled.Person else Icons.Outlined.Person,
                    gradient = AppColors.navGradientProfile,
                    selected = selectedTab == HomeTab.PERFIL
                )
            },
            label = { NavLabel("Perfil") },
            colors = itemColors
        )
        NavigationBarItem(
            selected = selectedTab == HomeTab.CONFIG,
            onClick = { onSelect(HomeTab.CONFIG) },
            icon = {
                NavIconBadge(
                    icon = if (selectedTab == HomeTab.CONFIG) Icons.Filled.Tune else Icons.Outlined.Tune,
                    gradient = AppColors.navGradientConfig,
                    selected = selectedTab == HomeTab.CONFIG
                )
            },
            label = { NavLabel("Ajustes") },
            colors = itemColors
        )
    }
}

@Composable
private fun NavLabel(text: String) {
    Text(
        text,
        maxLines = 1,
        overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis,
        style = MaterialTheme.typography.labelSmall,
        textAlign = TextAlign.Center
    )
}

@Composable
private fun NavIconBadge(icon: ImageVector, gradient: Brush, selected: Boolean) {
    Box(
        modifier = Modifier
            .size(32.dp)
            .background(gradient, RoundedCornerShape(11.dp))
            .then(if (!selected) Modifier.alpha(0.45f) else Modifier),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            icon,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(18.dp)
        )
    }
}

// region Dashboard

@Composable
private fun DashboardTab(
    checkins: List<CheckinEntity>,
    bodyMetrics: List<BodyMetricEntity>,
    fitnessGoal: FitnessGoalEntity?,
    userProfile: UserProfileEntity?,
    weeklyWorkoutPlan: WeeklyWorkoutPlanEntity?,
    dailyWorkouts: List<DailyWorkoutEntity>,
    customExercises: List<CustomExerciseEntity>,
    onSaveDailyWorkout: (DailyWorkoutEntity) -> Unit,
    onNavigateToImc: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    val today = LocalDate.now()
    val currentMonth = YearMonth.now()
    val daysInMonth = currentMonth.lengthOfMonth()
    val plan = weeklyWorkoutPlan ?: WeeklyWorkoutPlanEntity()

    val confirmed = checkins.filter { it.status == CheckinEntity.STATUS_CONFIRMADO }
    val currentMonthConfirmed = confirmed.filter { it.dayKey.startsWith(currentMonth.toString()) }
    val activeDaysMonth = currentMonthConfirmed.size
    val monthlyGoal = (fitnessGoal?.monthlyCheckinGoal ?: daysInMonth).coerceAtLeast(1)
    val progress = (activeDaysMonth.toFloat() / monthlyGoal.toFloat()).coerceIn(0f, 1f)
    val sequence = calculateCurrentSequence(confirmed)
    val latestMetric = bodyMetrics.firstOrNull()
    val todayDaily = dailyWorkouts.dailyFor(today)
    val bestWeek = calculateBestWeek(confirmed)

    var showActiveDaysDialog by remember { mutableStateOf(false) }
    var selectedWeekOffset by remember { mutableIntStateOf(0) }
    var showConfetti by remember { mutableStateOf(false) }

    val weekDates = currentWeekDates()
    val cardioRows = weekDates.map { date ->
        val configured = plannedTrainingFor(date, plan)
        val daily = dailyWorkouts.dailyFor(date)
        WorkoutDayRow(
            date = date,
            label = dayShortLabel(date),
            configuredType = configured,
            done = daily?.cardioDone == true,
            highlighted = configured.contains("Cardio", ignoreCase = true)
        )
    }
    val strengthRows = weekDates.map { date ->
        val configured = plannedTrainingFor(date, plan)
        val daily = dailyWorkouts.dailyFor(date)
        WorkoutDayRow(
            date = date,
            label = dayShortLabel(date),
            configuredType = configured,
            done = daily?.strengthDone == true,
            highlighted = configured.contains("Força", ignoreCase = true) || configured.contains("Muscul", ignoreCase = true)
        )
    }
    val todayCheckinDone = confirmed.any { it.dayKey == today.toString() }

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item { MotivationHeader() }

            item { TodayCheckinStatusCard(done = todayCheckinDone) }

            if (fitnessGoal == null) {
                item { GoalSetupPromptCard(onNavigateToProfile = onNavigateToProfile) }
            }

            item {
                GoalProgressCard(
                    activeDaysMonth = activeDaysMonth,
                    monthlyGoal = monthlyGoal,
                    weeklyGoal = fitnessGoal?.weeklyCheckinGoal ?: 5,
                    sequence = sequence,
                    progress = progress,
                    onClick = { showActiveDaysDialog = true }
                )
            }

            item {
                WaterIntakeCard(
                    latestMetric = latestMetric,
                    userProfile = userProfile,
                    daily = todayDaily,
                    dailyWorkouts = dailyWorkouts,
                    fitnessGoal = fitnessGoal,
                    onAdjustWater = { deltaMl ->
                        val base = todayDaily.orNew(today)
                        val recommendedMl = fitnessGoal?.dailyWaterGoalMl ?: latestMetric?.let {
                            (recommendedWaterLiters(it.weightKg, userProfile?.nivelAtividade ?: "Moderado") * 1000.0).toInt()
                        } ?: Int.MAX_VALUE
                        val newMl = (base.waterMlConsumed + deltaMl).coerceAtLeast(0)
                        val nowDone = newMl >= recommendedMl
                        onSaveDailyWorkout(base.copy(waterMlConsumed = newMl, waterGoalDone = nowDone, updatedAt = System.currentTimeMillis()))
                        if (nowDone && !base.waterGoalDone) showConfetti = true
                    },
                    onMarkGoalDone = {
                        val base = todayDaily.orNew(today)
                        val recommendedMl = fitnessGoal?.dailyWaterGoalMl ?: latestMetric?.let {
                            (recommendedWaterLiters(it.weightKg, userProfile?.nivelAtividade ?: "Moderado") * 1000.0).toInt()
                        } ?: (base.waterMlConsumed.coerceAtLeast(1))
                        onSaveDailyWorkout(base.copy(waterMlConsumed = recommendedMl, waterGoalDone = true, updatedAt = System.currentTimeMillis()))
                        showConfetti = true
                    },
                    onNavigateToImc = onNavigateToImc
                )
            }

            item {
                CardioWeekCard(
                    modifier = Modifier.fillMaxWidth(),
                    rows = cardioRows
                )
            }

            item {
                StrengthWeekCard(
                    modifier = Modifier.fillMaxWidth(),
                    rows = strengthRows,
                    targetSessions = strengthRows.count { it.highlighted }
                )
            }

            item {
                val weekValues = weekCheckinValues(confirmed, selectedWeekOffset)
                val datesForWeek = currentWeekDates(selectedWeekOffset)
                val checkedDays = weekValues.count { it > 0 }
                val weekPercent = checkedDays.toFloat() / 7f

                LightCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("Check-ins da semana", style = MaterialTheme.typography.titleMedium, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                            Text(weekLabel(selectedWeekOffset), color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                        }
                        if (checkedDays == 7) {
                            Icon(Icons.Outlined.EmojiEvents, contentDescription = "Semana perfeita!", tint = AppColors.Amber, modifier = Modifier.size(22.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                        }
                        Text(
                            "${(weekPercent * 100).toInt()}%",
                            color = AppColors.progressColor(weekPercent),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.horizontalScroll(rememberScrollState())) {
                        WeekFilterButton("Atual", selectedWeekOffset == 0) { selectedWeekOffset = 0 }
                        WeekFilterButton("-1 sem.", selectedWeekOffset == 1) { selectedWeekOffset = 1 }
                        WeekFilterButton("-2 sem.", selectedWeekOffset == 2) { selectedWeekOffset = 2 }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        datesForWeek.forEachIndexed { index, date ->
                            val done = weekValues.getOrElse(index) { 0 } > 0
                            val isToday = date == today
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(
                                            if (done) AppColors.StatusGood else AppColors.GlassSoft,
                                            CircleShape
                                        )
                                        .then(
                                            if (!done && isToday) Modifier.border(1.5.dp, AppColors.VioletDeep, CircleShape)
                                            else Modifier
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    if (done) {
                                        Icon(Icons.Outlined.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
                                    }
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    dayAbbrev(date),
                                    color = if (isToday) AppColors.VioletDeep else AppColors.TextMuted,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }

                    if (bestWeek.total > 0) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(AppColors.Border))
                        Spacer(modifier = Modifier.height(12.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.EmojiEvents, contentDescription = null, tint = AppColors.Amber, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                "Recorde: ${formatDate(bestWeek.start)} a ${formatDate(bestWeek.end)} · ${bestWeek.total} check-ins",
                                color = AppColors.TextSecondary,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }

        if (showConfetti) {
            ConfettiOverlay(onFinished = { showConfetti = false })
        }
    }

    if (showActiveDaysDialog) {
        ActiveDaysDialog(
            currentMonthConfirmed = currentMonthConfirmed,
            dailyWorkouts = dailyWorkouts,
            weeklyWorkoutPlan = plan,
            customExercises = customExercises,
            onDismiss = { showActiveDaysDialog = false }
        )
    }
}

@Composable
private fun MotivationHeader() {
    var quote by remember { mutableStateOf(MotivationalQuoteRepository.fallbackQuoteForToday()) }

    LaunchedEffect(LocalDate.now().toString()) {
        quote = MotivationalQuoteRepository.quoteForToday()
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height(30.dp)
                    .background(AppColors.Teal, RoundedCornerShape(2.dp))
            )
            Spacer(modifier = Modifier.width(10.dp))
            Icon(Icons.Outlined.Restaurant, contentDescription = null, tint = AppColors.Teal, modifier = Modifier.size(16.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                quote,
                color = AppColors.TextSecondary,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun TodayCheckinStatusCard(done: Boolean) {
    if (done) {
        val infiniteTransition = rememberInfiniteTransition(label = "checkinPulse")
        val pulse by infiniteTransition.animateFloat(
            initialValue = 1f,
            targetValue = 1.015f,
            animationSpec = androidx.compose.animation.core.infiniteRepeatable(
                animation = androidx.compose.animation.core.tween(1100, easing = androidx.compose.animation.core.FastOutSlowInEasing),
                repeatMode = androidx.compose.animation.core.RepeatMode.Reverse
            ),
            label = "checkinPulseScale"
        )

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer(scaleX = pulse, scaleY = pulse),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = Color.Transparent),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Brush.linearGradient(listOf(AppColors.StatusGood, Color(0xFF0FA36B))))
                    .padding(vertical = 20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("😄", fontSize = 30.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("Check-in de hoje", color = Color.White.copy(alpha = 0.85f), style = MaterialTheme.typography.bodySmall)
                    Text("Realizado!", color = Color.White, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                }
            }
        }
    } else {
        LightCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .background(AppColors.StatusDanger.copy(alpha = 0.12f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text("😢", fontSize = 22.sp)
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text("Check-in de hoje", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Text(
                    "Não realizado",
                    color = AppColors.StatusDanger,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun GoalSetupPromptCard(onNavigateToProfile: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Brush.linearGradient(listOf(AppColors.VioletDeep, AppColors.Violet)))
                .padding(18.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(44.dp).background(Color.White.copy(alpha = 0.18f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.Flag, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Configure suas metas", color = Color.White, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(
                            "Defina metas de check-in e água para acompanhar seu progresso com mais precisão.",
                            color = Color.White.copy(alpha = 0.85f),
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
                Button(
                    onClick = onNavigateToProfile,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Text("Definir agora", color = AppColors.VioletDeep, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.Outlined.ArrowForward, contentDescription = null, tint = AppColors.VioletDeep, modifier = Modifier.size(16.dp))
                }
            }
        }
    }
}

@Composable
private fun GoalProgressCard(
    activeDaysMonth: Int,
    monthlyGoal: Int,
    weeklyGoal: Int,
    sequence: Int,
    progress: Float,
    onClick: () -> Unit
) {
    val remaining = (monthlyGoal - activeDaysMonth).coerceAtLeast(0)

    LightCard(modifier = Modifier.fillMaxWidth().clickable { onClick() }) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.TrackChanges, contentDescription = null, tint = AppColors.VioletDeep)
            Spacer(modifier = Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Meta de dias ativos", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                Text(
                    if (remaining > 0) "Faltam $remaining check-ins para bater a meta" else "Meta do mês batida! 🎉",
                    color = if (remaining > 0) AppColors.TextSecondary else AppColors.StatusGood,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = if (remaining > 0) FontWeight.Normal else FontWeight.Bold
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
            DonutProgress(
                modifier = Modifier.weight(1f),
                progress = progress,
                title = "Dias ativos",
                valueText = "${(progress * 100).toInt()}%",
                subtitle = "$activeDaysMonth / $monthlyGoal check-ins"
            )
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatChip(icon = Icons.Outlined.CalendarMonth, value = "$monthlyGoal", label = "Meta mês", modifier = Modifier.weight(1f))
                    StatChip(icon = Icons.Outlined.EventAvailable, value = "$weeklyGoal", label = "Meta sem.", modifier = Modifier.weight(1f))
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatChip(icon = Icons.Outlined.LocalFireDepartment, value = "$sequence", label = "Sequência", modifier = Modifier.weight(1f))
                    StatChip(icon = Icons.Outlined.CheckCircle, value = "$activeDaysMonth", label = "Feitos", modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun StatChip(icon: ImageVector, value: String, label: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(icon, contentDescription = null, tint = AppColors.VioletDeep, modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(value, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
            }
            Text(label, color = AppColors.TextMuted, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun WaterIntakeCard(
    latestMetric: BodyMetricEntity?,
    userProfile: UserProfileEntity?,
    fitnessGoal: FitnessGoalEntity?,
    daily: DailyWorkoutEntity?,
    dailyWorkouts: List<DailyWorkoutEntity>,
    onAdjustWater: (Int) -> Unit,
    onMarkGoalDone: () -> Unit,
    onNavigateToImc: () -> Unit
) {
    val done = daily?.waterGoalDone == true
    val consumedMl = daily?.waterMlConsumed ?: 0
    var showWeeksDialog by remember { mutableStateOf(false) }

    LightCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(enabled = latestMetric != null) { showWeeksDialog = true },
        containerColor = if (done) AppColors.WaterGoalDoneBg else AppColors.Glass
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(42.dp).background(AppColors.waterGradient, CircleShape), contentAlignment = Alignment.Center) {
                Icon(Icons.Outlined.LocalDrink, contentDescription = null, tint = Color.White)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Hidratação recomendada", style = MaterialTheme.typography.titleMedium, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                Text(if (done) "Meta diária batida hoje" else "Registre a água que você bebeu", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            }
            if (latestMetric != null) {
                Icon(Icons.Outlined.ChevronRight, contentDescription = null, tint = AppColors.TextMuted)
            }
        }
        Spacer(modifier = Modifier.height(12.dp))

        if (latestMetric == null) {
            Text("Informe seu peso e calcule o IMC para vermos a quantidade de água recomendada.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(onClick = onNavigateToImc, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
                Icon(Icons.Outlined.MonitorWeight, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Preencher peso e IMC agora")
            }
        } else {
            val autoRecommendedMl = (recommendedWaterLiters(latestMetric.weightKg, userProfile?.nivelAtividade ?: "Moderado") * 1000.0).toInt()
            val recommendedMl = fitnessGoal?.dailyWaterGoalMl ?: autoRecommendedMl
            val liters = recommendedMl / 1000.0
            val fillProgress = (consumedMl.toFloat() / recommendedMl.toFloat()).coerceIn(0f, 1f)

            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                WaterBodyIndicator(progress = fillProgress, modifier = Modifier.size(width = 56.dp, height = 80.dp))
                Spacer(modifier = Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Row(verticalAlignment = Alignment.Bottom) {
                        Text("%.1f L".format(consumedMl / 1000.0), color = AppColors.Blue, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("/ %.1f L".format(liters), color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.padding(bottom = 4.dp))
                    }
                    Text("${(fillProgress * 100).toInt()}% da meta diária", color = AppColors.TextMuted, style = MaterialTheme.typography.bodySmall)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedButton(
                    onClick = { onAdjustWater(-250) },
                    modifier = Modifier.size(44.dp),
                    contentPadding = PaddingValues(0.dp),
                    shape = CircleShape
                ) { Icon(Icons.Outlined.Remove, contentDescription = "Remover 250ml") }

                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("250ml por copo", color = AppColors.TextMuted, style = MaterialTheme.typography.bodySmall)
                }

                OutlinedButton(
                    onClick = { onAdjustWater(250) },
                    modifier = Modifier.size(44.dp),
                    contentPadding = PaddingValues(0.dp),
                    shape = CircleShape
                ) { Icon(Icons.Outlined.Add, contentDescription = "Adicionar 250ml") }
            }

            Spacer(modifier = Modifier.height(12.dp))
            if (done) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = AppColors.StatusGood, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Meta de hoje batida!", color = AppColors.StatusGood, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                TextButton(onClick = onMarkGoalDone, modifier = Modifier.fillMaxWidth()) {
                    Text("Já bati minha meta de hoje", color = AppColors.Blue)
                }
            }
        }
    }

    if (showWeeksDialog) {
        WaterWeeksDialog(dailyWorkouts = dailyWorkouts, onDismiss = { showWeeksDialog = false })
    }
}

@Composable
private fun WaterBodyIndicator(progress: Float, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        val head = Path().apply {
            addOval(androidx.compose.ui.geometry.Rect(Offset(w * 0.28f, 0f), androidx.compose.ui.geometry.Size(w * 0.44f, w * 0.44f)))
        }
        val body = Path().apply {
            addRoundRect(
                androidx.compose.ui.geometry.RoundRect(
                    androidx.compose.ui.geometry.Rect(Offset(w * 0.12f, w * 0.4f), Offset(w * 0.88f, h)),
                    androidx.compose.ui.geometry.CornerRadius(w * 0.22f)
                )
            )
        }
        val silhouette = Path()
        silhouette.op(head, body, androidx.compose.ui.graphics.PathOperation.Union)

        clipPath(silhouette) {
            drawRect(color = AppColors.GlassSoft, size = size)
            val fillHeight = h * progress
            drawRect(
                brush = AppColors.waterGradient,
                topLeft = Offset(0f, h - fillHeight),
                size = androidx.compose.ui.geometry.Size(w, fillHeight)
            )
        }
        drawPath(silhouette, color = AppColors.Blue, style = Stroke(width = 2.dp.toPx()))
    }
}

private data class WaterWeekSummary(val start: LocalDate, val end: LocalDate, val daysAchieved: Int)

private fun waterWeeksAchieved(dailyWorkouts: List<DailyWorkoutEntity>): List<WaterWeekSummary> {
    val achievedDates = dailyWorkouts
        .filter { it.waterGoalDone }
        .mapNotNull { runCatching { LocalDate.parse(it.dateKey) }.getOrNull() }
    if (achievedDates.isEmpty()) return emptyList()

    return achievedDates
        .groupBy { weekStart(it) }
        .map { (start, dates) -> WaterWeekSummary(start, start.plusDays(6), dates.size) }
        .sortedByDescending { it.start }
}

@Composable
private fun WaterWeeksDialog(dailyWorkouts: List<DailyWorkoutEntity>, onDismiss: () -> Unit) {
    val weeks = waterWeeksAchieved(dailyWorkouts)

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = AppColors.Glass)) {
            Column(modifier = Modifier.padding(20.dp)) {
                DialogTitle("Semanas com meta batida", Icons.Outlined.LocalDrink, onDismiss)
                Text("Só aparecem aqui as semanas em que você bateu a meta de água em pelo menos um dia.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(14.dp))

                if (weeks.isEmpty()) {
                    Text("Nenhuma semana com meta de água batida ainda.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        weeks.forEach { week ->
                            Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
                                Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = AppColors.StatusGood)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("${formatDate(week.start)} a ${formatDate(week.end)}", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                                        Text("${week.daysAchieved} dia(s) com meta batida", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroIconBanner(icon: ImageVector, gradient: Brush, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(84.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(gradient),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier.size(56.dp).background(Color.White.copy(alpha = 0.22f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(30.dp))
        }
    }
}

@Composable
private fun GoalProgressRow(current: Int, target: Int, color: Color) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("Progresso da meta", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        Text("$current/${target.coerceAtLeast(1)} dias", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
    }
    Spacer(modifier = Modifier.height(8.dp))
    LinearProgressIndicator(
        progress = (current.toFloat() / target.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f),
        modifier = Modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(RoundedCornerShape(4.dp)),
        color = color,
        trackColor = AppColors.Border
    )
}

@Composable
private fun WeeklyBarChart(rows: List<WorkoutDayRow>, barGradient: Brush) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
        rows.forEach { row ->
            val pct = if (row.done) 1f else 0f
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .width(14.dp)
                        .height((46.dp * pct).coerceAtLeast(4.dp))
                        .background(if (row.done) barGradient else Brush.verticalGradient(listOf(AppColors.Border, AppColors.Border)), RoundedCornerShape(6.dp))
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(dayAbbrev(row.date).take(3), color = AppColors.TextMuted, style = MaterialTheme.typography.bodySmall)
                Text(
                    "${(pct * 100).toInt()}%",
                    color = if (row.done) AppColors.StatusGood else AppColors.TextMuted,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

private fun longestRun(rows: List<WorkoutDayRow>): Int {
    var best = 0
    var current = 0
    rows.forEach { row ->
        if (row.done) {
            current++
            best = maxOf(best, current)
        } else {
            current = 0
        }
    }
    return best
}

@Composable
private fun CardioWeekCard(modifier: Modifier = Modifier, rows: List<WorkoutDayRow>) {
    val doneDays = rows.count { it.done }
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.Glass),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            HeroIconBanner(icon = Icons.Outlined.DirectionsRun, gradient = AppColors.accentGradient)
            Spacer(modifier = Modifier.height(14.dp))
            Text("Cardio", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text("Desempenho da semana", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(16.dp))
            GoalProgressRow(current = doneDays, target = 7, color = AppColors.Teal)
            Spacer(modifier = Modifier.height(20.dp))
            WeeklyBarChart(rows = rows, barGradient = Brush.verticalGradient(listOf(AppColors.Teal, AppColors.Blue)))
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(AppColors.Border))
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatChip(icon = Icons.Outlined.CheckCircle, value = "$doneDays", label = "Sessões esta semana", modifier = Modifier.weight(1f))
                StatChip(icon = Icons.Outlined.LocalFireDepartment, value = "${longestRun(rows)}", label = "Melhor sequência", modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun StrengthWeekCard(modifier: Modifier = Modifier, rows: List<WorkoutDayRow>, targetSessions: Int) {
    val doneDays = rows.count { it.done }
    val target = if (targetSessions > 0) targetSessions else 7
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = AppColors.Glass),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            HeroIconBanner(icon = Icons.Outlined.FitnessCenter, gradient = Brush.linearGradient(listOf(AppColors.VioletDeep, AppColors.Violet)))
            Spacer(modifier = Modifier.height(14.dp))
            Text("Força", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Text("Ganho de força", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(16.dp))
            GoalProgressRow(current = doneDays, target = target, color = AppColors.VioletDeep)
            Spacer(modifier = Modifier.height(20.dp))
            WeeklyBarChart(rows = rows, barGradient = Brush.verticalGradient(listOf(AppColors.VioletDeep, AppColors.Violet)))
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.fillMaxWidth().height(1.dp).background(AppColors.Border))
            Spacer(modifier = Modifier.height(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatChip(icon = Icons.Outlined.CheckCircle, value = "$doneDays", label = "Sessões esta semana", modifier = Modifier.weight(1f))
                StatChip(
                    icon = Icons.Outlined.Flag,
                    value = if (targetSessions > 0) "$targetSessions" else "—",
                    label = if (targetSessions > 0) "Meta semanal" else "Configure no Perfil",
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun ActiveDaysDialog(
    currentMonthConfirmed: List<CheckinEntity>,
    dailyWorkouts: List<DailyWorkoutEntity>,
    weeklyWorkoutPlan: WeeklyWorkoutPlanEntity,
    customExercises: List<CustomExerciseEntity>,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = AppColors.Glass)) {
            Column(modifier = Modifier.padding(20.dp)) {
                DialogTitle("Dias ativos do mês", Icons.Outlined.TrackChanges, onDismiss)
                Text("Check-ins confirmados com o treino planejado ou marcado para cada dia.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(12.dp))

                val grouped = currentMonthConfirmed.groupBy { it.dayKey }.toSortedMap(compareByDescending { it })
                if (grouped.isEmpty()) {
                    Text("Nenhum check-in confirmado neste mês.", color = AppColors.TextSecondary)
                } else {
                    LazyColumn(modifier = Modifier.height(420.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        grouped.forEach { (dayKey, dayCheckins) ->
                            item(key = dayKey) {
                                val date = runCatching { LocalDate.parse(dayKey) }.getOrNull()
                                val daily = date?.let { dailyWorkouts.dailyFor(it) }
                                val dayLabel = date?.let { WeeklyWorkoutPlanEntity.DIAS_LABEL.getOrNull(it.dayOfWeek.value - 1) }
                                val personalizedExercises = dayLabel?.let { label -> customExercises.filter { it.diaSemana == label } }.orEmpty()
                                val training = date?.let { combinedTrainingLabel(it, weeklyWorkoutPlan, daily, customExercises) } ?: "Treino registrado"
                                Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(date?.let { fullDateLabel(it) } ?: dayKey, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        if (personalizedExercises.isNotEmpty()) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Icon(Icons.Outlined.FitnessCenter, contentDescription = null, tint = AppColors.VioletDeep, modifier = Modifier.size(14.dp))
                                                Spacer(modifier = Modifier.width(4.dp))
                                                Text("Treino personalizado", color = AppColors.VioletDeep, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
                                            }
                                            Spacer(modifier = Modifier.height(4.dp))
                                            personalizedExercises.forEach { exercicio ->
                                                Text(
                                                    "• ${exercicio.nome} (${exercicio.series}x${exercicio.repeticoes})",
                                                    color = AppColors.TextSecondary,
                                                    style = MaterialTheme.typography.bodySmall
                                                )
                                            }
                                        } else {
                                            Text(training, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        dayCheckins.forEach { checkin ->
                                            Text("• ${checkin.academiaNome}", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun DialogTitle(title: String, icon: ImageVector, onDismiss: () -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = AppColors.VioletDeep)
        Spacer(modifier = Modifier.width(8.dp))
        Text(title, style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
        IconButton(onClick = onDismiss) {
            Icon(Icons.Outlined.Close, contentDescription = "Fechar", tint = AppColors.TextPrimary)
        }
    }
}

// endregion

// region Calendar

@Composable
private fun CalendarTab(
    checkins: List<CheckinEntity>,
    weeklyWorkoutPlan: WeeklyWorkoutPlanEntity?,
    dailyWorkouts: List<DailyWorkoutEntity>,
    customExercises: List<CustomExerciseEntity>,
    onSaveDailyWorkout: (DailyWorkoutEntity) -> Unit,
    onToggleManualCheckin: (String, Boolean) -> Unit
) {
    val context = LocalContext.current
    val currentMonth = YearMonth.now()
    val today = LocalDate.now()
    var selectedDate by remember { mutableStateOf(today) }
    val plan = weeklyWorkoutPlan ?: WeeklyWorkoutPlanEntity()
    val selectedDaily = dailyWorkouts.dailyFor(selectedDate)
    var notes by remember(selectedDaily?.dateKey, selectedDaily?.workoutNotes) { mutableStateOf(selectedDaily?.workoutNotes ?: "") }
    var isEditingDay by remember(selectedDate) { mutableStateOf(false) }
    var showSaveSuccess by remember { mutableStateOf(false) }
    var celebrationPhrase by remember { mutableStateOf<String?>(null) }
    var showConfetti by remember { mutableStateOf(false) }

    val photoLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            runCatching { context.contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            val base = selectedDaily.orNew(selectedDate)
            onSaveDailyWorkout(base.copy(photoUri = it.toString(), updatedAt = System.currentTimeMillis()))
        }
    }

    var pendingCameraUri by remember { mutableStateOf<Uri?>(null) }
    var showPhotoSourceDialog by remember { mutableStateOf(false) }

    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            pendingCameraUri?.let { uri ->
                val base = selectedDaily.orNew(selectedDate)
                onSaveDailyWorkout(base.copy(photoUri = uri.toString(), updatedAt = System.currentTimeMillis()))
            }
        }
        pendingCameraUri = null
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) {
            val uri = CameraFileUtils.createCameraOutputUri(context, selectedDate.toString())
            pendingCameraUri = uri
            cameraLauncher.launch(uri)
        }
    }

    fun launchCamera() {
        val hasPermission = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        if (hasPermission) {
            val uri = CameraFileUtils.createCameraOutputUri(context, selectedDate.toString())
            pendingCameraUri = uri
            cameraLauncher.launch(uri)
        } else {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
    LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
        item {
            LightCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.CalendarMonth, contentDescription = null, tint = AppColors.VioletDeep)
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text("Calendário de treino", color = AppColors.TextPrimary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Adicione foto, treino do dia e controle de hidratação.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        item {
            CalendarMonthCard(
                month = currentMonth,
                selectedDate = selectedDate,
                checkins = checkins,
                dailyWorkouts = dailyWorkouts,
                onSelectDate = { selectedDate = it }
            )
        }

        item {
            LightCard(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    LegendItem(AppColors.StatusGood, "Check-in")
                    LegendItem(AppColors.Blue, "Água")
                    LegendItem(AppColors.Amber, "Treino")
                    LegendItem(AppColors.VioletDeep, "Foto")
                }
            }
        }

        item {
            val dayCheckins = checkins.filter { it.dayKey == selectedDate.toString() && it.status == CheckinEntity.STATUS_CONFIRMADO }
            val base = selectedDaily.orNew(selectedDate)
            LightCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(fullDateLabel(selectedDate), color = AppColors.TextPrimary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    if (!isEditingDay) {
                        IconButton(onClick = { isEditingDay = true }) {
                            Icon(Icons.Outlined.Edit, contentDescription = "Editar dia", tint = AppColors.VioletDeep)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                IndicatorLine("Treino planejado", plannedTrainingFor(selectedDate, plan, customExercises))
                Spacer(modifier = Modifier.height(8.dp))
                IndicatorLine("Treino registrado", combinedTrainingLabel(selectedDate, plan, base, customExercises))
                Spacer(modifier = Modifier.height(8.dp))
                IndicatorLine("Check-in", if (dayCheckins.isNotEmpty()) "${dayCheckins.size} confirmado(s)" else "Sem check-in confirmado")
                Spacer(modifier = Modifier.height(8.dp))
                IndicatorLine("Água", if (base.waterGoalDone) "Meta batida" else "Meta pendente")

                if (base.photoUri != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    UriImage(uriString = base.photoUri, modifier = Modifier.fillMaxWidth().height(220.dp).clip(RoundedCornerShape(18.dp)))
                }

                if (!base.workoutNotes.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Instruções de treino", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(base.workoutNotes, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyMedium)
                }

                if (isEditingDay) {
                    Spacer(modifier = Modifier.height(16.dp))

                    Text("Editar check-in do dia", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(8.dp))
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (dayCheckins.isNotEmpty()) AppColors.StatusGood.copy(alpha = 0.15f) else AppColors.GlassSoft
                        )
                    ) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = if (dayCheckins.isNotEmpty()) Icons.Outlined.CheckCircle else Icons.Outlined.Cancel,
                                contentDescription = null,
                                tint = if (dayCheckins.isNotEmpty()) AppColors.StatusGood else AppColors.StatusDanger
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                if (dayCheckins.isNotEmpty()) "Check-in confirmado neste dia" else "Marcar check-in neste dia",
                                color = AppColors.TextPrimary,
                                modifier = Modifier.weight(1f),
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Switch(
                                checked = dayCheckins.isNotEmpty(),
                                onCheckedChange = { marcar ->
                                    onToggleManualCheckin(selectedDate.toString(), marcar)
                                    if (marcar) {
                                        celebrationPhrase = MotivationalQuoteRepository.randomCheckinCelebration()
                                        showConfetti = true
                                    }
                                }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(14.dp))

                    Text("Sincronizado com o dashboard", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(8.dp))
                    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.DirectionsRun, contentDescription = null, tint = AppColors.VioletDeep)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Cardio realizado", color = AppColors.TextPrimary, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                            Switch(
                                checked = base.cardioDone,
                                onCheckedChange = { onSaveDailyWorkout(base.copy(cardioDone = it, updatedAt = System.currentTimeMillis())) }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.FitnessCenter, contentDescription = null, tint = AppColors.VioletDeep)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Força realizada", color = AppColors.TextPrimary, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                            Switch(
                                checked = base.strengthDone,
                                onCheckedChange = { onSaveDailyWorkout(base.copy(strengthDone = it, updatedAt = System.currentTimeMillis())) }
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("Instruções de treino") },
                        placeholder = { Text("Ex: Peito, tríceps e 20 min cardio") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Button(
                            modifier = Modifier.weight(1f),
                            onClick = { onSaveDailyWorkout(base.copy(waterGoalDone = !base.waterGoalDone, updatedAt = System.currentTimeMillis())) },
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = if (base.waterGoalDone) AppColors.StatusGood else AppColors.Blue)
                        ) {
                            Icon(Icons.Outlined.LocalDrink, contentDescription = null, tint = Color.White)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (base.waterGoalDone) "Água OK" else "Marcar água", color = Color.White)
                        }
                        OutlinedButton(modifier = Modifier.weight(1f), onClick = { showPhotoSourceDialog = true }, shape = RoundedCornerShape(16.dp)) {
                            Icon(Icons.Outlined.PhotoCamera, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Foto")
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = { isEditingDay = false },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(16.dp)
                        ) { Text("Cancelar") }
                        Button(
                            onClick = {
                                onSaveDailyWorkout(base.copy(workoutNotes = notes, updatedAt = System.currentTimeMillis()))
                                isEditingDay = false
                                showSaveSuccess = true
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
                        ) { Text("Salvar treino do dia", color = Color.White) }
                    }
                }
            }
        }
    }

        if (showConfetti) {
            ConfettiOverlay(onFinished = { showConfetti = false })
        }
    }

    if (showPhotoSourceDialog) {
        PhotoSourceDialog(
            onDismiss = { showPhotoSourceDialog = false },
            onChooseCamera = {
                showPhotoSourceDialog = false
                launchCamera()
            },
            onChooseGallery = {
                showPhotoSourceDialog = false
                photoLauncher.launch(arrayOf("image/*"))
            }
        )
    }

    celebrationPhrase?.let { phrase ->
        CheckinCelebrationDialog(phrase = phrase, onDismiss = { celebrationPhrase = null })
    }

    if (showSaveSuccess) {
        SaveSuccessDialog(onDismiss = { showSaveSuccess = false })
    }
}

@Composable
private fun SaveSuccessDialog(onDismiss: () -> Unit) {
    val scale = remember { androidx.compose.animation.core.Animatable(0.5f) }

    LaunchedEffect(Unit) {
        scale.animateTo(
            targetValue = 1f,
            animationSpec = androidx.compose.animation.core.spring(
                dampingRatio = androidx.compose.animation.core.Spring.DampingRatioMediumBouncy,
                stiffness = androidx.compose.animation.core.Spring.StiffnessLow
            )
        )
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.Glass),
            modifier = Modifier.graphicsLayer(scaleX = scale.value, scaleY = scale.value)
        ) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(AppColors.accentGradient, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.EmojiEvents, contentDescription = null, tint = Color.White, modifier = Modifier.size(38.dp))
                }
                Spacer(modifier = Modifier.height(18.dp))
                Text("Treino salvo!", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    "As informações do dia foram atualizadas com sucesso.",
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(22.dp))
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
                ) { Text("OK", color = Color.White) }
            }
        }
    }
}

private data class ConfettiParticle(
    val startX: Float,
    val color: Color,
    val fallDelay: Float,
    val horizontalDrift: Float,
    val rotationSpeed: Float,
    val particleSize: Float,
    val isCircle: Boolean
)

private val confettiPalette = listOf(
    Color(0xFFA855F7), Color(0xFF3B82F6), Color(0xFF22C55E),
    Color(0xFFF59E0B), Color(0xFFEC4899), Color(0xFF14B8A6)
)

@Composable
private fun ConfettiOverlay(onFinished: () -> Unit) {
    val particles = remember {
        List(90) {
            ConfettiParticle(
                startX = kotlin.random.Random.nextFloat(),
                color = confettiPalette.random(),
                fallDelay = kotlin.random.Random.nextFloat() * 0.25f,
                horizontalDrift = (kotlin.random.Random.nextFloat() - 0.5f) * 0.7f,
                rotationSpeed = (kotlin.random.Random.nextFloat() - 0.5f) * 900f,
                particleSize = kotlin.random.Random.nextFloat() * 7f + 5f,
                isCircle = kotlin.random.Random.nextBoolean()
            )
        }
    }
    val progress = remember { androidx.compose.animation.core.Animatable(0f) }

    LaunchedEffect(Unit) {
        progress.animateTo(
            targetValue = 1f,
            animationSpec = androidx.compose.animation.core.tween(durationMillis = 1700, easing = androidx.compose.animation.core.LinearEasing)
        )
        onFinished()
    }

    Canvas(modifier = Modifier.fillMaxSize()) {
        particles.forEach { p ->
            val local = ((progress.value - p.fallDelay) / (1f - p.fallDelay)).coerceIn(0f, 1f)
            if (local <= 0f) return@forEach
            val x = (p.startX + p.horizontalDrift * local) * size.width
            val y = local * local * size.height * 1.05f
            val alpha = (1f - local)
            rotate(degrees = p.rotationSpeed * local, pivot = Offset(x, y)) {
                if (p.isCircle) {
                    drawCircle(color = p.color.copy(alpha = alpha), radius = p.particleSize, center = Offset(x, y))
                } else {
                    drawRect(
                        color = p.color.copy(alpha = alpha),
                        topLeft = Offset(x - p.particleSize / 2, y - p.particleSize),
                        size = androidx.compose.ui.geometry.Size(p.particleSize, p.particleSize * 1.8f)
                    )
                }
            }
        }
    }
}

@Composable
private fun CheckinCelebrationDialog(phrase: String, onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(28.dp), colors = CardDefaults.cardColors(containerColor = AppColors.Glass)) {
            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .background(AppColors.accentGradient, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Outlined.EmojiEvents, contentDescription = null, tint = Color.White, modifier = Modifier.size(38.dp))
                }
                Spacer(modifier = Modifier.height(18.dp))
                Text("Parabéns! 🎉", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(phrase, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.height(22.dp))
                Button(
                    onClick = onDismiss,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
                ) { Text("Continuar", color = Color.White) }
            }
        }
    }
}

@Composable
private fun PhotoSourceDialog(
    onDismiss: () -> Unit,
    onChooseCamera: () -> Unit,
    onChooseGallery: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = AppColors.Glass)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Adicionar foto", color = AppColors.TextPrimary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Escolha de onde importar a foto do treino.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onChooseCamera() },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(40.dp).background(AppColors.accentGradient, CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Outlined.PhotoCamera, contentDescription = null, tint = Color.White) }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Câmera", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Card(
                    modifier = Modifier.fillMaxWidth().clickable { onChooseGallery() },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)
                ) {
                    Row(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier.size(40.dp).background(AppColors.waterGradient, CircleShape),
                            contentAlignment = Alignment.Center
                        ) { Icon(Icons.Outlined.PhotoLibrary, contentDescription = null, tint = Color.White) }
                        Spacer(modifier = Modifier.width(12.dp))
                        Text("Galeria", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                TextButton(onClick = onDismiss, modifier = Modifier.fillMaxWidth()) { Text("Cancelar") }
            }
        }
    }
}

@Composable
private fun CalendarMonthCard(
    month: YearMonth,
    selectedDate: LocalDate,
    checkins: List<CheckinEntity>,
    dailyWorkouts: List<DailyWorkoutEntity>,
    onSelectDate: (LocalDate) -> Unit
) {
    val first = month.atDay(1)
    val offset = first.dayOfWeek.value - 1
    val cells = List(offset) { null } + (1..month.lengthOfMonth()).map { month.atDay(it) }
    val today = LocalDate.now()
    val confirmedDays = checkins.filter { it.status == CheckinEntity.STATUS_CONFIRMADO }.map { it.dayKey }.toSet()

    LightCard(modifier = Modifier.fillMaxWidth()) {
        Text("${monthName(month.monthValue)} ${month.year}", color = AppColors.TextPrimary, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(12.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf("S", "T", "Q", "Q", "S", "S", "D").forEach { Text(it, modifier = Modifier.weight(1f), textAlign = TextAlign.Center, color = AppColors.TextMuted, style = MaterialTheme.typography.bodySmall) }
        }
        Spacer(modifier = Modifier.height(6.dp))
        cells.chunked(7).forEach { week ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                week.forEach { date ->
                    if (date == null) {
                        Spacer(modifier = Modifier.weight(1f).height(42.dp))
                    } else {
                        val daily = dailyWorkouts.dailyFor(date)
                        val selected = date == selectedDate
                        val checked = confirmedDays.contains(date.toString())
                        val hasPhoto = daily?.photoUri != null
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(46.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    when {
                                        selected -> AppColors.VioletDeep
                                        checked -> AppColors.StatusGood.copy(alpha = 0.18f)
                                        date == today -> AppColors.Blue.copy(alpha = 0.14f)
                                        else -> AppColors.GlassSoft
                                    }
                                )
                                .border(1.dp, if (selected) AppColors.VioletDeep else AppColors.Border, RoundedCornerShape(14.dp))
                                .clickable { onSelectDate(date) },
                            contentAlignment = Alignment.Center
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(date.dayOfMonth.toString(), color = if (selected) Color.White else AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                                    if (daily?.waterGoalDone == true) Dot(AppColors.Blue)
                                    if (daily?.cardioDone == true || daily?.strengthDone == true) Dot(AppColors.Amber)
                                    if (hasPhoto) Dot(AppColors.VioletDeep)
                                }
                            }
                            if (checked) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .padding(2.dp)
                                        .size(14.dp)
                                        .background(AppColors.StatusGood, CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        Icons.Outlined.Check,
                                        contentDescription = "Check-in confirmado",
                                        tint = Color.White,
                                        modifier = Modifier.size(10.dp)
                                    )
                                }
                            }
                        }
                    }
                }
                repeat(7 - week.size) { Spacer(modifier = Modifier.weight(1f).height(42.dp)) }
            }
            Spacer(modifier = Modifier.height(6.dp))
        }
    }
}

@Composable
private fun Dot(color: Color) {
    Box(modifier = Modifier.size(5.dp).background(color, CircleShape))
}

@Composable
private fun LegendItem(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(8.dp).background(color, CircleShape))
        Spacer(modifier = Modifier.width(6.dp))
        Text(label, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
    }
}

// endregion

// region IMC

private data class BmiCategoryRow(val range: String, val category: String, val color: Color)

private val bmiReferenceTable = listOf(
    BmiCategoryRow("Abaixo de 18.5", "Abaixo do peso", AppColors.StatusInfo),
    BmiCategoryRow("18.5 – 24.9", "Peso normal", AppColors.StatusGood),
    BmiCategoryRow("25.0 – 29.9", "Sobrepeso", AppColors.StatusWarning),
    BmiCategoryRow("30.0 – 34.9", "Obesidade grau I", AppColors.StatusAlert),
    BmiCategoryRow("35.0 – 39.9", "Obesidade grau II", AppColors.StatusAlert),
    BmiCategoryRow("40.0 ou mais", "Obesidade grau III", AppColors.StatusDanger)
)

private fun idealWeightRange(heightMeters: Double): Pair<Double, Double> {
    return (18.5 * heightMeters * heightMeters) to (24.9 * heightMeters * heightMeters)
}

private fun ageBasedBmiNote(idade: Int?): String? = when {
    idade == null -> null
    idade < 18 -> "Você tem $idade anos: as faixas de IMC acima são para adultos. Para menores de 18, o ideal é avaliação por curva de crescimento com um pediatra."
    idade >= 65 -> "Aos $idade anos, diversas diretrizes geriátricas consideram uma faixa de IMC um pouco mais alta (aproximadamente 23 a 30) como protetora nessa idade. Vale conversar com um médico para uma meta individualizada."
    else -> null
}

@Composable
private fun ImcTab(bodyMetrics: List<BodyMetricEntity>, userProfile: UserProfileEntity?, onSaveMetric: (Double, Double) -> Unit) {
    var altura by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    val latest = bodyMetrics.firstOrNull()
    var isEditingMetric by remember { mutableStateOf(latest == null) }

    LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
        item {
            LightCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.MonitorWeight, contentDescription = null, tint = AppColors.Blue)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Meu IMC", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                    if (latest != null && !isEditingMetric) {
                        IconButton(onClick = {
                            isEditingMetric = true
                            altura = latest.heightMeters.toString()
                            peso = latest.weightKg.toString()
                        }) {
                            Icon(Icons.Outlined.Edit, contentDescription = "Editar altura e peso", tint = AppColors.VioletDeep)
                        }
                    }
                }

                if (!isEditingMetric && latest != null) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        MetricInfoCard("Altura", "${latest.heightMeters} m", modifier = Modifier.weight(1f))
                        MetricInfoCard("Peso", "${latest.weightKg} kg", modifier = Modifier.weight(1f))
                    }
                } else {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Informe altura e peso para calcular e salvar seu histórico corporal.", style = MaterialTheme.typography.bodySmall, color = AppColors.TextSecondary)
                    Spacer(modifier = Modifier.height(14.dp))
                    OutlinedTextField(value = altura, onValueChange = { altura = autoFormatHeight(it) }, label = { Text("Altura em metros") }, placeholder = { Text("Ex: 175 vira 1.75") }, modifier = Modifier.fillMaxWidth(), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedTextField(value = peso, onValueChange = { peso = it }, label = { Text("Peso em kg") }, placeholder = { Text("Ex: 82.5") }, modifier = Modifier.fillMaxWidth(), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
                    Spacer(modifier = Modifier.height(10.dp))
                    error?.let { Text(it, color = AppColors.StatusDanger, style = MaterialTheme.typography.bodySmall); Spacer(modifier = Modifier.height(8.dp)) }
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        if (latest != null) {
                            OutlinedButton(
                                onClick = {
                                    isEditingMetric = false
                                    error = null
                                    altura = ""
                                    peso = ""
                                },
                                modifier = Modifier.weight(1f),
                                shape = RoundedCornerShape(16.dp)
                            ) { Text("Cancelar") }
                        }
                        Button(
                            onClick = {
                                val h = altura.replace(",", ".").toDoubleOrNull()
                                val w = peso.replace(",", ".").toDoubleOrNull()
                                if (h == null || w == null || h <= 0.0 || w <= 0.0) {
                                    error = "Informe altura e peso válidos."
                                } else {
                                    error = null
                                    onSaveMetric(h, w)
                                    altura = ""
                                    peso = ""
                                    isEditingMetric = false
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
                        ) { Text("Calcular e salvar", color = Color.White) }
                    }
                }
            }
        }

        item {
            if (latest != null) {
                LightCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Último registro", style = MaterialTheme.typography.titleMedium, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        MetricInfoCard("Altura", "${latest.heightMeters} m", modifier = Modifier.weight(1f))
                        MetricInfoCard("Peso", "${latest.weightKg} kg", modifier = Modifier.weight(1f))
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        MetricInfoCard("IMC", "%.1f".format(latest.bmi), modifier = Modifier.weight(1f), accentColor = AppColors.Blue)
                        MetricInfoCard("Classificação", latest.category, modifier = Modifier.weight(1f), accentColor = AppColors.bmiCategoryColor(latest.category))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text("Registrado em: ${DateKeys.formatDateTime(latest.createdAt)}", style = MaterialTheme.typography.bodySmall, color = AppColors.TextSecondary)
                }
            } else {
                LightCard(modifier = Modifier.fillMaxWidth()) {
                    Text("Calcule seu IMC para visualizar sua análise aqui.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                }
            }
        }

        if (latest != null) {
            item {
                val (idealMin, idealMax) = idealWeightRange(latest.heightMeters)
                val diff = latest.weightKg - idealMax
                LightCard(modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.TrackChanges, contentDescription = null, tint = AppColors.Teal)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Peso ideal para sua altura", style = MaterialTheme.typography.titleMedium, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "Entre %.1f kg e %.1f kg, considerando a faixa de IMC normal (18.5 a 24.9) para ${latest.heightMeters} m de altura.".format(idealMin, idealMax),
                        color = AppColors.TextSecondary,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        when {
                            diff > 0.5 -> "Você está %.1f kg acima dessa faixa.".format(diff)
                            latest.weightKg < idealMin -> "Você está %.1f kg abaixo dessa faixa.".format(idealMin - latest.weightKg)
                            else -> "Seu peso atual está dentro da faixa considerada ideal."
                        },
                        color = if (latest.weightKg in idealMin..idealMax) AppColors.StatusGood else AppColors.StatusWarning,
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Bold
                    )
                    ageBasedBmiNote(userProfile?.idade)?.let { note ->
                        Spacer(modifier = Modifier.height(10.dp))
                        Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = AppColors.VioletSoft)) {
                            Row(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                                Icon(Icons.Outlined.Info, contentDescription = null, tint = AppColors.VioletDeep, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(note, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }

        item {
            LightCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.TableChart, contentDescription = null, tint = AppColors.Violet)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Tabela de referência (OMS)", style = MaterialTheme.typography.titleMedium, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text("Classificação padrão de IMC para adultos, segundo a Organização Mundial da Saúde.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(12.dp))
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    bmiReferenceTable.forEach { row ->
                        val isCurrent = latest?.category == row.category
                        Card(
                            shape = RoundedCornerShape(12.dp),
                            colors = CardDefaults.cardColors(containerColor = if (isCurrent) row.color.copy(alpha = 0.15f) else AppColors.GlassSoft)
                        ) {
                            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Box(modifier = Modifier.size(10.dp).background(row.color, CircleShape))
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(row.category, color = AppColors.TextPrimary, modifier = Modifier.weight(1f), fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal)
                                Text(row.range, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                                if (isCurrent) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Icon(Icons.Outlined.CheckCircle, contentDescription = "Sua faixa atual", tint = row.color, modifier = Modifier.size(16.dp))
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// endregion

// region Reports

private data class PlannedReport(val title: String, val description: String, val icon: ImageVector, val tint: Color)

private val plannedReports = listOf(
    PlannedReport("Evolução de peso", "Gráfico do seu peso e IMC ao longo do tempo.", Icons.Outlined.MonitorWeight, AppColors.Blue),
    PlannedReport("Frequência mensal", "Comparativo de check-ins mês a mês.", Icons.Outlined.CalendarMonth, AppColors.VioletDeep),
    PlannedReport("Hidratação", "Quantos dias você bateu a meta de água no mês.", Icons.Outlined.LocalDrink, Color(0xFF0EA5E9)),
    PlannedReport("Cardio x Força", "Equilíbrio entre os tipos de treino realizados.", Icons.Outlined.FitnessCenter, AppColors.Teal),
    PlannedReport("Fotos de evolução", "Linha do tempo com as fotos registradas no calendário.", Icons.Outlined.PhotoCamera, AppColors.Amber)
)

@Composable
private fun ReportsTab() {
    LazyColumn(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.spacedBy(12.dp), contentPadding = PaddingValues(bottom = 12.dp)) {
        item {
            LightCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Outlined.Assessment, contentDescription = null, tint = AppColors.VioletDeep)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Relatórios", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    "Estamos preparando relatórios detalhados sobre sua evolução. Em breve você vai poder acompanhar tudo isso aqui.",
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }

        items(plannedReports, key = { it.title }) { report ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier.size(40.dp).background(report.tint.copy(alpha = 0.15f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(report.icon, contentDescription = null, tint = report.tint, modifier = Modifier.size(20.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(report.title, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                        Text(report.description, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                    Card(shape = RoundedCornerShape(10.dp), colors = CardDefaults.cardColors(containerColor = AppColors.VioletSoft)) {
                        Text(
                            "Em breve",
                            color = AppColors.VioletDeep,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }
    }
}

// endregion

// region Nutrition

private data class ScanDraft(val photoUri: String, val carbsPer100g: Double, val productName: String?)

@Composable
private fun NutritionTab(
    nutritionScans: List<NutritionScanEntity>,
    onSaveNutritionScan: (String, Double, String?) -> Unit,
    onDeleteNutritionScan: (NutritionScanEntity) -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var pendingPhotoUri by remember { mutableStateOf<Uri?>(null) }
    var isProcessing by remember { mutableStateOf(false) }
    var scanDraft by remember { mutableStateOf<ScanDraft?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        val uri = pendingPhotoUri
        if (success && uri != null) {
            isProcessing = true
            scope.launch {
                val recognizedText = recognizeLabelText(context, uri)
                val carbs = extractCarbsGrams(recognizedText) ?: 0.0
                val productGuess = recognizedText.lineSequence()
                    .map { it.trim() }
                    .firstOrNull { it.length in 3..40 && it.any { ch -> ch.isLetter() } }
                scanDraft = ScanDraft(photoUri = uri.toString(), carbsPer100g = carbs, productName = productGuess)
                isProcessing = false
            }
        } else {
            pendingPhotoUri = null
        }
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
        if (granted) {
            val uri = CameraFileUtils.createCameraOutputUri(context, "nutri_scan")
            pendingPhotoUri = uri
            cameraLauncher.launch(uri)
        }
    }

    fun launchCamera() {
        val hasPermission = ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        if (hasPermission) {
            val uri = CameraFileUtils.createCameraOutputUri(context, "nutri_scan")
            pendingPhotoUri = uri
            cameraLauncher.launch(uri)
        } else {
            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    val grouped = remember(nutritionScans) {
        nutritionScans.groupBy { it.dateKey }.toSortedMap(compareByDescending { it })
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(bottom = 12.dp)
    ) {
        item {
            LightCard(modifier = Modifier.fillMaxWidth()) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier.size(44.dp).background(AppColors.navGradientNutrition, CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Outlined.Fastfood, contentDescription = null, tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text("Nutrição", style = MaterialTheme.typography.titleLarge, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                        Text("Fotografe o rótulo e veja se é saudável em carboidratos.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }

        item {
            Button(
                onClick = { launchCamera() },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep),
                enabled = !isProcessing
            ) {
                Icon(Icons.Outlined.PhotoCamera, contentDescription = null, tint = Color.White)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isProcessing) "Lendo rótulo..." else "Escanear rótulo da embalagem", color = Color.White)
            }
        }

        if (isProcessing) {
            item {
                LinearProgressIndicator(modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(4.dp)), color = AppColors.VioletDeep, trackColor = AppColors.Border)
            }
        }

        item {
            Text("Histórico", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        }

        if (nutritionScans.isEmpty()) {
            item {
                LightCard(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        "Nenhum item escaneado ainda. Toque em \"Escanear rótulo\" para começar seu histórico de hoje.",
                        color = AppColors.TextMuted,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        } else {
            grouped.forEach { (dateKey, scans) ->
                item(key = "nutri_header_$dateKey") {
                    Text(nutritionDateLabel(dateKey), color = AppColors.VioletDeep, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                }
                items(scans, key = { it.id }) { scan ->
                    NutritionScanRow(scan = scan, onDelete = { onDeleteNutritionScan(scan) })
                }
            }
        }
    }

    scanDraft?.let { draft ->
        NutritionScanConfirmDialog(
            draft = draft,
            onDismiss = { scanDraft = null },
            onConfirm = { carbs, productName ->
                onSaveNutritionScan(draft.photoUri, carbs, productName)
                scanDraft = null
            }
        )
    }
}

@Composable
private fun NutritionScanRow(scan: NutritionScanEntity, onDelete: () -> Unit) {
    val color = classificationColor(scan.classification)
    Card(shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            UriImage(uriString = scan.photoUri, modifier = Modifier.size(56.dp).clip(RoundedCornerShape(14.dp)))
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    scan.productName?.takeIf { it.isNotBlank() } ?: "Item escaneado",
                    color = AppColors.TextPrimary,
                    fontWeight = FontWeight.Bold,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
                Text("${formatCarbs(scan.carbsPer100g)} g de carboidratos / 100g", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(4.dp))
                Card(shape = RoundedCornerShape(999.dp), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f))) {
                    Text(
                        scan.classification,
                        color = color,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                }
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Outlined.Delete, contentDescription = "Remover item", tint = AppColors.StatusDanger)
            }
        }
    }
}

@Composable
private fun NutritionScanConfirmDialog(
    draft: ScanDraft,
    onDismiss: () -> Unit,
    onConfirm: (Double, String?) -> Unit
) {
    var carbsText by remember { mutableStateOf(if (draft.carbsPer100g > 0) formatCarbs(draft.carbsPer100g) else "") }
    var productName by remember { mutableStateOf(draft.productName ?: "") }
    val carbsValue = carbsText.replace(",", ".").toDoubleOrNull()
    val classification = carbsValue?.let { NutritionScanEntity.classify(it) }

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = AppColors.Glass)) {
            Column(modifier = Modifier.padding(20.dp)) {
                DialogTitle("Confirmar leitura", Icons.Outlined.Fastfood, onDismiss)
                Text(
                    "Confira o valor de carboidratos lido no rótulo (por 100g). Corrija se necessário antes de salvar.",
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(12.dp))
                UriImage(
                    uriString = draft.photoUri,
                    modifier = Modifier.fillMaxWidth().height(160.dp).clip(RoundedCornerShape(18.dp))
                )
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(
                    value = productName,
                    onValueChange = { productName = it },
                    label = { Text("Nome do produto (opcional)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = carbsText,
                    onValueChange = { carbsText = it },
                    label = { Text("Carboidratos por 100g") },
                    placeholder = { Text("Ex: 45") },
                    leadingIcon = { Icon(Icons.Outlined.Restaurant, contentDescription = null) },
                    suffix = { Text("g") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
                Spacer(modifier = Modifier.height(12.dp))
                if (classification != null) {
                    val color = classificationColor(classification)
                    Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = color.copy(alpha = 0.15f))) {
                        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = color, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(classification, color = color, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                } else {
                    Text("Informe o valor de carboidratos para ver a classificação.", color = AppColors.TextMuted, style = MaterialTheme.typography.bodySmall)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f), shape = RoundedCornerShape(14.dp)) {
                        Text("Cancelar")
                    }
                    Button(
                        onClick = { carbsValue?.let { onConfirm(it, productName) } },
                        enabled = carbsValue != null && carbsValue >= 0,
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
                    ) { Text("Salvar", color = Color.White) }
                }
            }
        }
    }
}

private fun classificationColor(classification: String): Color = when (classification) {
    NutritionScanEntity.CLASSIFICACAO_BAIXO -> AppColors.StatusGood
    NutritionScanEntity.CLASSIFICACAO_MODERADO -> AppColors.StatusWarning
    else -> AppColors.StatusDanger
}

private fun formatCarbs(value: Double): String {
    val rounded = kotlin.math.round(value * 10) / 10.0
    return if (rounded == rounded.toLong().toDouble()) "${rounded.toLong()}" else rounded.toString()
}

private fun nutritionDateLabel(dateKey: String): String {
    val date = runCatching { LocalDate.parse(dateKey) }.getOrNull() ?: return dateKey
    val today = LocalDate.now()
    return when (date) {
        today -> "Hoje"
        today.minusDays(1) -> "Ontem"
        else -> fullDateLabel(date)
    }
}

/** Executa o OCR (Google ML Kit, on-device) sobre a foto e retorna o texto reconhecido. */
private suspend fun recognizeLabelText(context: android.content.Context, uri: Uri): String = withContext(Dispatchers.IO) {
    try {
        val image = InputImage.fromFilePath(context, uri)
        val recognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
        val result = recognizer.process(image).await()
        result.text
    } catch (e: Exception) {
        ""
    }
}

/** Procura por uma linha mencionando "carboidrato" e extrai o primeiro número (em gramas) associado a ela. */
private fun extractCarbsGrams(rawText: String): Double? {
    val numberRegex = Regex("(\\d+(?:[.,]\\d+)?)")
    val lines = rawText.lines()
    for ((index, line) in lines.withIndex()) {
        if (line.contains("carboidrat", ignoreCase = true)) {
            numberRegex.find(line)?.let { match ->
                return match.groupValues[1].replace(",", ".").toDoubleOrNull()
            }
            if (index + 1 < lines.size) {
                numberRegex.find(lines[index + 1])?.let { match ->
                    return match.groupValues[1].replace(",", ".").toDoubleOrNull()
                }
            }
        }
    }
    return null
}

// endregion

// region Profile

@Composable
private fun ProfileTab(
    nomeUsuario: String,
    userProfile: UserProfileEntity?,
    fitnessGoal: FitnessGoalEntity?,
    weeklyWorkoutPlan: WeeklyWorkoutPlanEntity?,
    latestMetric: BodyMetricEntity?,
    customExercises: List<CustomExerciseEntity>,
    onSaveProfile: (Int?, String, String, String, Double?, String?) -> Unit,
    onSaveGoal: (Int, Int, Int?) -> Unit,
    onSaveWeeklyPlan: (WeeklyWorkoutPlanEntity) -> Unit,
    onAddCustomExercise: (String, String, Int, String) -> Unit,
    onRemoveCustomExercise: (CustomExerciseEntity) -> Unit
) {
    val context = LocalContext.current
    var idade by remember(userProfile) { mutableStateOf(userProfile?.idade?.toString() ?: "") }
    var genero by remember(userProfile) { mutableStateOf(userProfile?.genero ?: UserProfileEntity.GENEROS.last()) }
    var nivelAtividade by remember(userProfile) { mutableStateOf(userProfile?.nivelAtividade ?: "Moderado") }
    var objetivo by remember(userProfile) { mutableStateOf(userProfile?.objetivoPrincipal ?: "Saúde geral") }
    var pesoMeta by remember(userProfile) { mutableStateOf(userProfile?.pesoMetaKg?.toString() ?: "") }
    var profilePhotoUri by remember(userProfile) { mutableStateOf(userProfile?.profilePhotoUri) }
    var isEditingPersonalInfo by remember { mutableStateOf(userProfile == null) }
    var showSavedMessage by remember { mutableStateOf(false) }

    LaunchedEffect(showSavedMessage) {
        if (showSavedMessage) {
            kotlinx.coroutines.delay(2500)
            showSavedMessage = false
        }
    }

    val monthlyGoal = fitnessGoal?.monthlyCheckinGoal ?: 20
    val weeklyGoal = fitnessGoal?.weeklyCheckinGoal ?: 5
    var monthly by remember(monthlyGoal) { mutableStateOf(monthlyGoal.toString()) }
    var weekly by remember(weeklyGoal) { mutableStateOf(weeklyGoal.toString()) }
    var dailyWaterGoal by remember(fitnessGoal) { mutableStateOf(fitnessGoal?.dailyWaterGoalMl?.toString() ?: "") }
    var isEditingGoal by remember { mutableStateOf(fitnessGoal == null) }

    val planBase = weeklyWorkoutPlan ?: WeeklyWorkoutPlanEntity()
    var planDays by remember(weeklyWorkoutPlan) { mutableStateOf(planBase.asOrderedList()) }

    val profilePhotoLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri: Uri? ->
        uri?.let {
            runCatching { context.contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            profilePhotoUri = it.toString()
            onSaveProfile(idade.toIntOrNull(), genero, nivelAtividade, objetivo, pesoMeta.replace(",", ".").toDoubleOrNull(), it.toString())
        }
    }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        LightCard(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                ProfileAvatar(uriString = profilePhotoUri, fallbackName = nomeUsuario, modifier = Modifier.size(74.dp))
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(nomeUsuario, style = MaterialTheme.typography.headlineSmall, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                    Text("Perfil e metas pessoais", style = MaterialTheme.typography.bodySmall, color = AppColors.TextSecondary)
                }
                IconButton(onClick = { profilePhotoLauncher.launch(arrayOf("image/*")) }) {
                    Icon(Icons.Outlined.PhotoCamera, contentDescription = "Alterar foto", tint = AppColors.VioletDeep)
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Row(modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ProfileStatPill("Idade", idade.ifBlank { "—" })
                ProfileStatPill("Gênero", genero)
                ProfileStatPill("Nível", nivelAtividade)
                latestMetric?.let { ProfileStatPill("IMC", "%.1f".format(it.bmi)) }
            }
        }

        ProfileSection(Icons.Outlined.Person, "Dados pessoais", "Usados para recomendações personalizadas.") {
            if (showSavedMessage) {
                Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = AppColors.StatusGood.copy(alpha = 0.15f))) {
                    Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = AppColors.StatusGood)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Perfil salvo com sucesso!", color = AppColors.StatusGood, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }

            if (!isEditingPersonalInfo) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    IndicatorLine("Idade", idade.ifBlank { "Não informado" })
                    IndicatorLine("Gênero", genero)
                    IndicatorLine("Nível de atividade", nivelAtividade)
                    IndicatorLine("Objetivo principal", objetivo)
                    IndicatorLine("Peso-meta", pesoMeta.ifBlank { "Não informado" }.let { if (it == "Não informado") it else "$it kg" })
                }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = { isEditingPersonalInfo = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Outlined.Edit, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Editar dados pessoais")
                }
            } else {
                OutlinedTextField(value = idade, onValueChange = { idade = it }, label = { Text("Idade") }, leadingIcon = { Icon(Icons.Outlined.Cake, contentDescription = null) }, modifier = Modifier.fillMaxWidth(), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number))
                Spacer(modifier = Modifier.height(14.dp))
                Text("Gênero", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(6.dp))
                ChipGroup(UserProfileEntity.GENEROS, genero) { genero = it }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Nível de atividade", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(6.dp))
                ChipGroup(UserProfileEntity.NIVEIS_ATIVIDADE, nivelAtividade) { nivelAtividade = it }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Objetivo principal", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(6.dp))
                ChipGroup(UserProfileEntity.OBJETIVOS, objetivo) { objetivo = it }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(value = pesoMeta, onValueChange = { pesoMeta = it }, label = { Text("Peso-meta (kg)") }, placeholder = { Text("Ex: 70") }, leadingIcon = { Icon(Icons.Outlined.MonitorWeight, contentDescription = null) }, modifier = Modifier.fillMaxWidth(), singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal))
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        onSaveProfile(idade.toIntOrNull(), genero, nivelAtividade, objetivo, pesoMeta.replace(",", ".").toDoubleOrNull(), profilePhotoUri)
                        isEditingPersonalInfo = false
                        showSavedMessage = true
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
                ) { Text("Salvar perfil", color = Color.White) }
            }
        }

        ProfileSection(Icons.Outlined.Flag, "Metas de check-in e água", "Defina a meta mensal, semanal e a meta diária de água.") {
            if (!isEditingGoal) {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    IndicatorLine("Meta mensal de check-ins", monthly.ifBlank { "$monthlyGoal" })
                    IndicatorLine("Meta semanal de check-ins", weekly.ifBlank { "$weeklyGoal" })
                    IndicatorLine(
                        "Meta diária de água",
                        dailyWaterGoal.toIntOrNull()?.let { "%.1f L".format(it / 1000.0) } ?: "Automática (calculada pelo peso)"
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedButton(
                    onClick = { isEditingGoal = true },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Outlined.Edit, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Editar metas")
                }
            } else {
                OutlinedTextField(value = monthly, onValueChange = { monthly = it }, label = { Text("Meta mensal de check-ins") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true)
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(value = weekly, onValueChange = { weekly = it }, label = { Text("Meta semanal de check-ins") }, modifier = Modifier.fillMaxWidth(), keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number), singleLine = true)
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = dailyWaterGoal,
                    onValueChange = { dailyWaterGoal = it },
                    label = { Text("Meta diária de água (ml)") },
                    placeholder = { Text("Deixe em branco para calcular automaticamente") },
                    leadingIcon = { Icon(Icons.Outlined.LocalDrink, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = {
                        onSaveGoal(
                            (monthly.toIntOrNull() ?: monthlyGoal).coerceAtLeast(1),
                            (weekly.toIntOrNull() ?: weeklyGoal).coerceAtLeast(1),
                            dailyWaterGoal.toIntOrNull()?.coerceAtLeast(1)
                        )
                        isEditingGoal = false
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.Blue)
                ) { Text("Salvar metas", color = Color.White) }
            }
        }

        ProfileSection(Icons.Outlined.EventAvailable, "Treino da semana", "Configure o tipo de treino planejado para cada dia.") {
            WeeklyWorkoutPlanEntity.DIAS_LABEL.forEachIndexed { index, dayLabel ->
                val exerciciosDoDia = customExercises.filter { it.diaSemana == dayLabel }
                val temTreinoPersonalizado = exerciciosDoDia.isNotEmpty()

                Text(dayLabel, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(6.dp))

                if (temTreinoPersonalizado) {
                    Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = AppColors.VioletSoft)) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Outlined.FitnessCenter, contentDescription = null, tint = AppColors.VioletDeep, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Treino personalizado ativo", color = AppColors.VioletDeep, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            exerciciosDoDia.forEach { exercicio ->
                                Text(
                                    "• ${exercicio.nome} (${exercicio.series}x${exercicio.repeticoes})",
                                    color = AppColors.TextPrimary,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                "Gerencie esses exercícios em \"Treino personalizado\", mais abaixo.",
                                color = AppColors.TextSecondary,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                } else {
                    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        WeeklyWorkoutPlanEntity.TIPOS_TREINO.forEach { tipo ->
                            val selected = tipo == planDays[index]
                            Chip(label = tipo, selected = selected) {
                                planDays = planDays.toMutableList().also { it[index] = tipo }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
            Button(
                onClick = { onSaveWeeklyPlan(WeeklyWorkoutPlanEntity.fromOrderedList(planDays)) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
            ) { Text("Salvar treino da semana", color = Color.White) }
        }

        CustomWorkoutSection(
            customExercises = customExercises,
            onAddCustomExercise = onAddCustomExercise,
            onRemoveCustomExercise = onRemoveCustomExercise
        )
    }
}


private data class CommonExercise(val nome: String, val categoria: String, val icon: ImageVector, val tint: Color)

private val commonExercisesCatalog = listOf(
    // Peito
    CommonExercise("Supino reto", "Peito", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Supino inclinado", "Peito", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Supino declinado", "Peito", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Crucifixo reto", "Peito", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Crucifixo inclinado", "Peito", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Crossover", "Peito", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Flexão de braço", "Peito", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Peck deck", "Peito", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),

    // Costas
    CommonExercise("Levantamento terra", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Puxada frontal", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Puxada por trás", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Remada curvada", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Remada cavalinho", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Remada unilateral", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Remada baixa (cabo)", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Barra fixa", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Pull-over", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Hiperextensão lombar", "Costas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),

    // Pernas
    CommonExercise("Agachamento livre", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Agachamento smith", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Leg press", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Cadeira extensora", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Mesa flexora", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Cadeira flexora", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Afundo (passada)", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Stiff", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Elevação pélvica", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Panturrilha em pé", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Panturrilha sentado", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Abdução de quadril", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Adução de quadril", "Pernas", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),

    // Ombros
    CommonExercise("Desenvolvimento com halteres", "Ombros", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Desenvolvimento máquina", "Ombros", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Elevação lateral", "Ombros", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Elevação frontal", "Ombros", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Remada alta", "Ombros", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Crucifixo inverso", "Ombros", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Encolhimento de ombros", "Ombros", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),

    // Braços
    CommonExercise("Rosca direta", "Braços", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Rosca alternada", "Braços", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Rosca martelo", "Braços", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Rosca scott", "Braços", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Tríceps corda", "Braços", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Tríceps testa", "Braços", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Tríceps francês", "Braços", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),
    CommonExercise("Mergulho (paralelas)", "Braços", Icons.Outlined.FitnessCenter, AppColors.VioletDeep),

    // Abdômen
    CommonExercise("Abdominal supra", "Abdômen", Icons.Outlined.SelfImprovement, AppColors.Teal),
    CommonExercise("Abdominal infra", "Abdômen", Icons.Outlined.SelfImprovement, AppColors.Teal),
    CommonExercise("Abdominal oblíquo", "Abdômen", Icons.Outlined.SelfImprovement, AppColors.Teal),
    CommonExercise("Prancha", "Abdômen", Icons.Outlined.SelfImprovement, AppColors.Teal),
    CommonExercise("Prancha lateral", "Abdômen", Icons.Outlined.SelfImprovement, AppColors.Teal),
    CommonExercise("Elevação de pernas", "Abdômen", Icons.Outlined.SelfImprovement, AppColors.Teal),
    CommonExercise("Abdominal na roda", "Abdômen", Icons.Outlined.SelfImprovement, AppColors.Teal),

    // Cardio
    CommonExercise("Corrida", "Cardio", Icons.Outlined.DirectionsRun, AppColors.Blue),
    CommonExercise("Caminhada", "Cardio", Icons.Outlined.DirectionsRun, AppColors.Blue),
    CommonExercise("Bicicleta ergométrica", "Cardio", Icons.Outlined.DirectionsBike, AppColors.Blue),
    CommonExercise("Elíptico", "Cardio", Icons.Outlined.DirectionsRun, AppColors.Blue),
    CommonExercise("Escada (stairmaster)", "Cardio", Icons.Outlined.DirectionsRun, AppColors.Blue),
    CommonExercise("Pular corda", "Cardio", Icons.Outlined.DirectionsRun, AppColors.Blue),
    CommonExercise("HIIT", "Cardio", Icons.Outlined.DirectionsRun, AppColors.Blue),

    // Funcional
    CommonExercise("Burpee", "Funcional", Icons.Outlined.SelfImprovement, AppColors.Amber),
    CommonExercise("Kettlebell swing", "Funcional", Icons.Outlined.SelfImprovement, AppColors.Amber),
    CommonExercise("Agachamento com salto", "Funcional", Icons.Outlined.SelfImprovement, AppColors.Amber),
    CommonExercise("Mountain climber", "Funcional", Icons.Outlined.SelfImprovement, AppColors.Amber),
    CommonExercise("Battle rope", "Funcional", Icons.Outlined.SelfImprovement, AppColors.Amber)
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CustomWorkoutSection(
    customExercises: List<CustomExerciseEntity>,
    onAddCustomExercise: (String, String, Int, String) -> Unit,
    onRemoveCustomExercise: (CustomExerciseEntity) -> Unit
) {
    var dia by remember { mutableStateOf(CustomExerciseEntity.DIAS_OPCOES.first()) }
    var showDayEditor by remember { mutableStateOf(false) }

    ProfileSection(
        Icons.Outlined.FitnessCenter,
        "Treino personalizado",
        "Escolha o dia, selecione os exercícios de uma vez e edite quando quiser adicionar ou remover."
    ) {
        Text("Dia", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        Spacer(modifier = Modifier.height(6.dp))
        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            CustomExerciseEntity.DIAS_OPCOES.forEach { opcao ->
                Chip(label = opcao, selected = opcao == dia) { dia = opcao }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { showDayEditor = true },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
        ) {
            Icon(Icons.Outlined.Edit, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Ver / editar treino de $dia", color = Color.White)
        }

        val grouped = customExercises.groupBy { it.diaSemana }
        val diasComTreino = CustomExerciseEntity.DIAS_OPCOES.filter { grouped[it].orEmpty().isNotEmpty() }

        Spacer(modifier = Modifier.height(16.dp))
        if (diasComTreino.isNotEmpty()) {
            Text("Treinos configurados", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(8.dp))
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                diasComTreino.forEach { diaLabel ->
                    val exercicios = grouped[diaLabel].orEmpty()
                    DaySummaryRow(
                        dayLabel = diaLabel,
                        exerciseNames = exercicios.joinToString(", ") { it.nome },
                        count = exercicios.size,
                        onEdit = { dia = diaLabel; showDayEditor = true }
                    )
                }
            }
        } else {
            Text(
                "Nenhum treino personalizado cadastrado ainda. Selecione um dia acima para começar.",
                color = AppColors.TextMuted,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }

    if (showDayEditor) {
        DayWorkoutEditDialog(
            dia = dia,
            existingExercises = customExercises.filter { it.diaSemana == dia },
            onDismiss = { showDayEditor = false },
            onAddCustomExercise = onAddCustomExercise,
            onRemoveCustomExercise = onRemoveCustomExercise
        )
    }
}

@Composable
private fun DaySummaryRow(dayLabel: String, exerciseNames: String, count: Int, onEdit: () -> Unit) {
    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(dayLabel, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                    Spacer(modifier = Modifier.width(6.dp))
                    Card(shape = RoundedCornerShape(999.dp), colors = CardDefaults.cardColors(containerColor = AppColors.VioletSoft)) {
                        Text(
                            "$count",
                            color = AppColors.VioletDeep,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.bodySmall,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 1.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    exerciseNames,
                    color = AppColors.TextSecondary,
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 1,
                    overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            IconButton(onClick = onEdit) {
                Icon(Icons.Outlined.Edit, contentDescription = "Editar treino de $dayLabel", tint = AppColors.VioletDeep)
            }
        }
    }
}

@Composable
private fun DayWorkoutEditDialog(
    dia: String,
    existingExercises: List<CustomExerciseEntity>,
    onDismiss: () -> Unit,
    onAddCustomExercise: (String, String, Int, String) -> Unit,
    onRemoveCustomExercise: (CustomExerciseEntity) -> Unit
) {
    val catalogNames = remember { commonExercisesCatalog.map { it.nome }.toSet() }
    val existingCatalogNames = remember(existingExercises) {
        existingExercises.filter { it.nome in catalogNames }.map { it.nome }.toSet()
    }
    val avulsoExercises = remember(existingExercises) {
        existingExercises.filterNot { it.nome in catalogNames }
    }

    var query by remember { mutableStateOf("") }
    val selected = remember(existingExercises) { mutableStateOf(existingCatalogNames) }
    val filtered = remember(query) {
        if (query.isBlank()) commonExercisesCatalog
        else commonExercisesCatalog.filter { it.nome.contains(query, ignoreCase = true) }
    }
    val grouped = remember(filtered) { filtered.groupBy { it.categoria } }

    var showAddAvulso by remember { mutableStateOf(false) }
    var avulsoNome by remember { mutableStateOf("") }
    var avulsoSeries by remember { mutableStateOf("3") }
    var avulsoReps by remember { mutableStateOf("10-12") }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            shape = RoundedCornerShape(26.dp),
            colors = CardDefaults.cardColors(containerColor = AppColors.Glass),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                DialogTitle("Treino de $dia", Icons.Outlined.FitnessCenter, onDismiss)
                Text("Marque os exercícios desse dia. Você pode voltar aqui a qualquer momento para adicionar ou remover.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    label = { Text("Buscar por nome") },
                    placeholder = { Text("Ex: supino, agachamento, corrida...") },
                    leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Spacer(modifier = Modifier.height(12.dp))

                if (filtered.isEmpty()) {
                    Text("Nenhum exercício encontrado.", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodyMedium)
                } else {
                    LazyColumn(modifier = Modifier.height(320.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        grouped.forEach { (categoria, exercicios) ->
                            item(key = "header_$categoria") {
                                Text(
                                    categoria,
                                    color = AppColors.VioletDeep,
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(top = 8.dp, bottom = 4.dp)
                                )
                            }
                            items(exercicios, key = { it.nome }) { exercicio ->
                                val isSelected = exercicio.nome in selected.value
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable {
                                            selected.value = if (isSelected) selected.value - exercicio.nome else selected.value + exercicio.nome
                                        },
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(containerColor = if (isSelected) AppColors.VioletSoft else AppColors.GlassSoft)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(exercicio.icon, contentDescription = null, tint = exercicio.tint, modifier = Modifier.size(18.dp))
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(exercicio.nome, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodyMedium, modifier = Modifier.weight(1f))
                                        Icon(
                                            if (isSelected) Icons.Outlined.CheckCircle else Icons.Outlined.Add,
                                            contentDescription = null,
                                            tint = if (isSelected) AppColors.VioletDeep else AppColors.TextMuted
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                if (avulsoExercises.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(14.dp))
                    Text("Exercícios avulsos", color = AppColors.VioletDeep, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        avulsoExercises.forEach { exercicio ->
                            Card(shape = RoundedCornerShape(14.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
                                Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(exercicio.nome, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodyMedium)
                                        Text("${exercicio.series} séries × ${exercicio.repeticoes} repetições", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                                    }
                                    IconButton(onClick = { onRemoveCustomExercise(exercicio) }) {
                                        Icon(Icons.Outlined.Delete, contentDescription = "Remover exercício", tint = AppColors.StatusDanger)
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                if (!showAddAvulso) {
                    TextButton(onClick = { showAddAvulso = true }, modifier = Modifier.fillMaxWidth()) {
                        Icon(Icons.Outlined.Add, contentDescription = null, tint = AppColors.VioletDeep)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Adicionar exercício avulso (fora da lista)", color = AppColors.VioletDeep)
                    }
                } else {
                    OutlinedTextField(
                        value = avulsoNome,
                        onValueChange = { avulsoNome = it },
                        label = { Text("Nome do exercício") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = avulsoSeries,
                            onValueChange = { avulsoSeries = it },
                            label = { Text("Séries") },
                            modifier = Modifier.weight(1f),
                            singleLine = true,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                        )
                        OutlinedTextField(
                            value = avulsoReps,
                            onValueChange = { avulsoReps = it },
                            label = { Text("Repetições") },
                            placeholder = { Text("Ex: 10-12") },
                            modifier = Modifier.weight(1f),
                            singleLine = true
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { showAddAvulso = false; avulsoNome = "" }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(14.dp)) {
                            Text("Cancelar")
                        }
                        Button(
                            onClick = {
                                val seriesInt = avulsoSeries.toIntOrNull()?.coerceAtLeast(1) ?: 1
                                if (avulsoNome.isNotBlank()) {
                                    onAddCustomExercise(dia, avulsoNome.trim(), seriesInt, avulsoReps.ifBlank { "-" })
                                    avulsoNome = ""
                                    avulsoSeries = "3"
                                    avulsoReps = "10-12"
                                    showAddAvulso = false
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(14.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.Teal)
                        ) { Text("Adicionar", color = Color.White) }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = {
                        val toAdd = selected.value - existingCatalogNames
                        val toRemove = existingCatalogNames - selected.value
                        toAdd.forEach { nome -> onAddCustomExercise(dia, nome, 3, "10-12") }
                        toRemove.forEach { nome ->
                            existingExercises.firstOrNull { it.nome == nome }?.let { onRemoveCustomExercise(it) }
                        }
                        onDismiss()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
                ) {
                    Text("Salvar treino de $dia", color = Color.White)
                }
            }
        }
    }
}

// endregion

// region Config

@Composable
private fun ConfigTab(
    permissionsGranted: Boolean,
    onRequestPermissions: () -> Unit,
    notificationsEnabled: Boolean,
    onToggleNotifications: (Boolean) -> Unit,
    checkinRemindersEnabled: Boolean,
    onToggleCheckinReminders: (Boolean) -> Unit,
    autoMonitoringEnabled: Boolean,
    onToggleAutoMonitoring: (Boolean) -> Unit,
    weightUnit: String,
    onChangeWeightUnit: (String) -> Unit,
    monitoringEnabled: Boolean,
    onLogout: () -> Unit,
    onDeleteAllData: () -> Unit
) {
    var showDeleteConfirm by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        LightCard(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.Settings, contentDescription = null, tint = AppColors.VioletDeep)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Ajustes", color = AppColors.TextPrimary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(if (monitoringEnabled) "Monitoramento ativo" else "Monitoramento parado", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        }

        SettingSwitch("Notificações", "Receber alertas do aplicativo", notificationsEnabled, onToggleNotifications)
        SettingSwitch("Lembretes de check-in", "Receber lembrete quando houver sugestão pendente", checkinRemindersEnabled, onToggleCheckinReminders)
        SettingSwitch("Monitoramento automático", "Iniciar detecção quando abrir o app", autoMonitoringEnabled, onToggleAutoMonitoring)

        LightCard(modifier = Modifier.fillMaxWidth()) {
            Text("Unidade de peso", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Chip("kg", weightUnit == "kg") { onChangeWeightUnit("kg") }
                Chip("lb", weightUnit == "lb") { onChangeWeightUnit("lb") }
            }
        }

        LightCard(modifier = Modifier.fillMaxWidth()) {
            Text("Permissões", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(6.dp))
            Text(if (permissionsGranted) "Permissões necessárias concedidas." else "Permissões pendentes para localização/notificação.", color = AppColors.TextSecondary)
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(onClick = onRequestPermissions, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
                Text("Revisar permissões")
            }
        }

        LightCard(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.DeleteForever, contentDescription = null, tint = AppColors.StatusDanger)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Zona de risco", color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                "Apaga permanentemente todos os dados salvos no app neste aparelho: perfil, IMC, check-ins, treinos e fotos. Essa ação não pode ser desfeita.",
                color = AppColors.TextSecondary,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = { showDeleteConfirm = true },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = AppColors.StatusDanger)
            ) {
                Icon(Icons.Outlined.DeleteForever, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Excluir todos os dados")
            }
        }

        Button(onClick = onLogout, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp), colors = ButtonDefaults.buttonColors(containerColor = AppColors.StatusDanger)) {
            Icon(Icons.Outlined.Logout, contentDescription = null, tint = Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("Sair", color = Color.White)
        }
    }

    if (showDeleteConfirm) {
        Dialog(onDismissRequest = { showDeleteConfirm = false }) {
            Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = AppColors.Glass)) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Outlined.WarningAmber, contentDescription = null, tint = AppColors.StatusDanger)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Tem certeza?", color = AppColors.TextPrimary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        "Todos os seus dados (perfil, IMC, check-ins, treinos e fotos) serão apagados permanentemente deste aparelho. Isso não pode ser desfeito.",
                        color = AppColors.TextSecondary,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedButton(onClick = { showDeleteConfirm = false }, modifier = Modifier.weight(1f), shape = RoundedCornerShape(16.dp)) {
                            Text("Cancelar")
                        }
                        Button(
                            onClick = {
                                showDeleteConfirm = false
                                onDeleteAllData()
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.StatusDanger)
                        ) {
                            Text("Excluir tudo", color = Color.White)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingSwitch(title: String, subtitle: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    LightCard(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                Text(subtitle, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            }
            Switch(checked = checked, onCheckedChange = onCheckedChange)
        }
    }
}

// endregion

// region Components

@Composable
private fun LightCard(modifier: Modifier = Modifier, containerColor: Color = AppColors.Glass, content: @Composable () -> Unit) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) { Column(modifier = Modifier.padding(18.dp)) { content() } }
}

@Composable
private fun SummaryCard(modifier: Modifier = Modifier, icon: ImageVector, title: String, value: String, subtitle: String) {
    LightCard(modifier = modifier) {
        Icon(icon, contentDescription = null, tint = AppColors.Blue, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.height(10.dp))
        Text(title, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
        Text(value, color = AppColors.TextPrimary, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(subtitle, color = AppColors.TextMuted, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun IndicatorLine(label: String, value: String) {
    Card(shape = RoundedCornerShape(16.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
        Row(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Outlined.Flag, contentDescription = null, tint = AppColors.Blue, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(label, color = AppColors.TextSecondary, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodySmall)
            Text(value, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
        }
    }
}

@Composable
private fun DonutProgress(modifier: Modifier = Modifier, progress: Float, title: String, valueText: String, subtitle: String) {
    val color = AppColors.progressColor(progress)
    Column(modifier = modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(title, color = AppColors.TextPrimary, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(10.dp))
        Box(contentAlignment = Alignment.Center) {
            Canvas(modifier = Modifier.size(150.dp)) {
                val strokeWidth = 18.dp.toPx()
                drawArc(color = AppColors.Border, startAngle = -90f, sweepAngle = 360f, useCenter = false, style = Stroke(width = strokeWidth, cap = StrokeCap.Round))
                drawArc(color = color, startAngle = -90f, sweepAngle = progress.coerceIn(0f, 1f) * 360f, useCenter = false, style = Stroke(width = strokeWidth, cap = StrokeCap.Round))
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(valueText, color = color, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                Text(subtitle, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center)
            }
        }
    }
}


@Composable
private fun BarChart(values: List<Int>, labels: List<String>) {
    Column {
        BoxWithConstraints(modifier = Modifier.fillMaxWidth().height(170.dp)) {
            val maxValue = (values.maxOrNull() ?: 1).coerceAtLeast(1).toFloat()
            val chartHeight = maxHeight
            Row(modifier = Modifier.fillMaxSize(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Bottom) {
                values.forEach { value ->
                    val ratio = (value / maxValue).coerceIn(0f, 1f)
                    Box(
                        modifier = Modifier
                            .width(26.dp)
                            .height((chartHeight * ratio).coerceAtLeast(6.dp))
                            .background(Brush.verticalGradient(listOf(AppColors.VioletDeep, AppColors.Blue)), RoundedCornerShape(12.dp))
                    )
                }
            }
        }
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            labels.forEach { Text(it, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall) }
        }
    }
}

@Composable
private fun MetricInfoCard(label: String, value: String, modifier: Modifier = Modifier, accentColor: Color = AppColors.TextPrimary) {
    Card(modifier = modifier, shape = RoundedCornerShape(18.dp), colors = CardDefaults.cardColors(containerColor = AppColors.GlassSoft)) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(label, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            Text(value, color = accentColor, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ProfileSection(icon: ImageVector, title: String, subtitle: String, content: @Composable () -> Unit) {
    LightCard(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = AppColors.VioletDeep)
            Spacer(modifier = Modifier.width(8.dp))
            Column {
                Text(title, color = AppColors.TextPrimary, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(subtitle, color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            }
        }
        Spacer(modifier = Modifier.height(14.dp))
        content()
    }
}

@Composable
private fun ProfileStatPill(label: String, value: String) {
    Card(shape = RoundedCornerShape(999.dp), colors = CardDefaults.cardColors(containerColor = AppColors.VioletSoft)) {
        Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
            Text("$label: ", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
            Text(value, color = AppColors.TextPrimary, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ChipGroup(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    Row(modifier = Modifier.horizontalScroll(rememberScrollState()), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEach { Chip(it, it == selected) { onSelect(it) } }
    }
}

@Composable
private fun Chip(label: String, selected: Boolean, onClick: () -> Unit) {
    Box(
        modifier = Modifier
            .clickable { onClick() }
            .background(if (selected) AppColors.VioletDeep else AppColors.GlassSoft, RoundedCornerShape(14.dp))
            .border(1.dp, if (selected) AppColors.VioletDeep else AppColors.Border, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp, vertical = 9.dp)
    ) { Text(label, color = if (selected) Color.White else AppColors.TextPrimary, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Bold) }
}

@Composable
private fun WeekFilterButton(label: String, selected: Boolean, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        colors = ButtonDefaults.buttonColors(containerColor = if (selected) AppColors.VioletDeep else AppColors.GlassSoft)
    ) { Text(label, color = if (selected) Color.White else AppColors.TextPrimary) }
}

@Composable
private fun ProfileAvatar(uriString: String?, fallbackName: String, modifier: Modifier = Modifier) {
    Box(modifier = modifier.clip(CircleShape).background(AppColors.VioletSoft), contentAlignment = Alignment.Center) {
        if (uriString != null) {
            UriImage(uriString = uriString, modifier = Modifier.fillMaxSize().clip(CircleShape))
        } else {
            Text(fallbackName.firstOrNull()?.uppercase() ?: "U", color = AppColors.VioletDeep, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun UriImage(uriString: String, modifier: Modifier = Modifier) {
    val context = LocalContext.current
    var image by remember(uriString) { mutableStateOf<androidx.compose.ui.graphics.ImageBitmap?>(null) }

    LaunchedEffect(uriString) {
        image = withContext(Dispatchers.IO) {
            runCatching {
                context.contentResolver.openInputStream(Uri.parse(uriString))?.use { input ->
                    BitmapFactory.decodeStream(input)?.asImageBitmap()
                }
            }.getOrNull()
        }
    }

    if (image != null) {
        Image(bitmap = image!!, contentDescription = null, modifier = modifier, contentScale = ContentScale.Crop)
    } else {
        Box(modifier = modifier.background(AppColors.GlassSoft), contentAlignment = Alignment.Center) {
            Icon(Icons.Outlined.PhotoCamera, contentDescription = null, tint = AppColors.TextMuted)
        }
    }
}

// endregion

// region Helpers

private fun List<DailyWorkoutEntity>.dailyFor(date: LocalDate): DailyWorkoutEntity? = firstOrNull { it.dateKey == date.toString() }
private fun DailyWorkoutEntity?.orNew(date: LocalDate): DailyWorkoutEntity = this ?: DailyWorkoutEntity(dateKey = date.toString())

private fun recommendedWaterLiters(weightKg: Double, nivelAtividade: String): Double {
    val mlPerKg = when (nivelAtividade) {
        "Sedentário" -> 30.0
        "Leve" -> 33.0
        "Moderado" -> 35.0
        "Intenso" -> 40.0
        else -> 35.0
    }
    return (weightKg * mlPerKg) / 1000.0
}

private fun monthName(month: Int): String = when (month) {
    1 -> "Janeiro"
    2 -> "Fevereiro"
    3 -> "Março"
    4 -> "Abril"
    5 -> "Maio"
    6 -> "Junho"
    7 -> "Julho"
    8 -> "Agosto"
    9 -> "Setembro"
    10 -> "Outubro"
    11 -> "Novembro"
    12 -> "Dezembro"
    else -> "Mês"
}

private fun weekLabel(offset: Int): String = when (offset) {
    0 -> "Semana atual"
    1 -> "Semana anterior"
    2 -> "Duas semanas atrás"
    else -> "Semana"
}

private fun weekStart(date: LocalDate): LocalDate = date.minusDays((date.dayOfWeek.value - 1).toLong())
private fun currentWeekDates(offset: Int = 0): List<LocalDate> {
    val start = weekStart(LocalDate.now()).minusWeeks(offset.toLong())
    return (0..6).map { start.plusDays(it.toLong()) }
}

private fun weekCheckinValues(checkins: List<CheckinEntity>, offset: Int): List<Int> {
    val days = currentWeekDates(offset)
    val keys = checkins.map { it.dayKey }
    return days.map { date -> keys.count { it == date.toString() } }
}

private fun calculateBestWeek(checkins: List<CheckinEntity>): BestWeek {
    val dates = checkins.mapNotNull { runCatching { LocalDate.parse(it.dayKey) }.getOrNull() }
    if (dates.isEmpty()) {
        val start = weekStart(LocalDate.now())
        return BestWeek(start, start.plusDays(6), 0, List(7) { 0 })
    }
    val bestStart = dates.groupBy { weekStart(it) }.maxByOrNull { it.value.size }!!.key
    val values = (0..6).map { offset ->
        val date = bestStart.plusDays(offset.toLong())
        dates.count { it == date }
    }
    return BestWeek(bestStart, bestStart.plusDays(6), values.sum(), values)
}

private fun calculateCurrentSequence(checkins: List<CheckinEntity>): Int {
    val confirmedDays = checkins.mapNotNull { runCatching { LocalDate.parse(it.dayKey) }.getOrNull() }.toSet()
    if (confirmedDays.isEmpty()) return 0
    var cursor = LocalDate.now()
    var sequence = 0
    while (confirmedDays.contains(cursor)) {
        sequence++
        cursor = cursor.minusDays(1)
    }
    return sequence
}

private fun plannedTrainingFor(date: LocalDate, plan: WeeklyWorkoutPlanEntity, customExercises: List<CustomExerciseEntity> = emptyList()): String {
    val dayLabel = WeeklyWorkoutPlanEntity.DIAS_LABEL.getOrNull(date.dayOfWeek.value - 1)
    val personalized = customExercises.filter { it.diaSemana == dayLabel }
    if (personalized.isNotEmpty()) {
        return personalized.joinToString(" • ") { it.nome }
    }
    val index = date.dayOfWeek.value - 1
    return plan.asOrderedList().getOrElse(index) { "Livre" }
}

private fun combinedTrainingLabel(date: LocalDate, plan: WeeklyWorkoutPlanEntity, daily: DailyWorkoutEntity?, customExercises: List<CustomExerciseEntity> = emptyList()): String {
    val dayLabel = WeeklyWorkoutPlanEntity.DIAS_LABEL.getOrNull(date.dayOfWeek.value - 1)
    val personalized = customExercises.filter { it.diaSemana == dayLabel }
    if (personalized.isNotEmpty()) {
        return personalized.joinToString(" • ") { it.nome }
    }
    val manual = buildList {
        if (daily?.cardioDone == true) add("Cardio")
        if (daily?.strengthDone == true) add("Força")
        if (!daily?.workoutNotes.isNullOrBlank()) add(daily!!.workoutNotes)
    }
    return if (manual.isNotEmpty()) manual.joinToString(" • ") else plannedTrainingFor(date, plan)
}

private fun dayAbbrev(date: LocalDate): String = when (date.dayOfWeek.value) {
    1 -> "Seg"
    2 -> "Ter"
    3 -> "Qua"
    4 -> "Qui"
    5 -> "Sex"
    6 -> "Sáb"
    else -> "Dom"
}

private fun dayShortLabel(date: LocalDate): String {
    val name = when (date.dayOfWeek.value) {
        1 -> "Seg"
        2 -> "Ter"
        3 -> "Qua"
        4 -> "Qui"
        5 -> "Sex"
        6 -> "Sáb"
        else -> "Dom"
    }
    return "$name, ${date.dayOfMonth.toString().padStart(2, '0')}"
}

private fun fullDateLabel(date: LocalDate): String = "${dayShortLabel(date)} de ${monthName(date.monthValue)}"
private fun formatDate(date: LocalDate): String = date.format(DateTimeFormatter.ofPattern("dd/MM"))

private fun autoFormatHeight(raw: String): String {
    val cleaned = raw.replace(",", ".")
    if (cleaned.contains(".")) return cleaned
    val digits = cleaned.filter { it.isDigit() }
    return if (digits.length <= 1) digits else "${digits[0]}.${digits.substring(1)}"
}

// endregion