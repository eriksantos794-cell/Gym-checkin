package com.gymcheckin.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cake
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.MonitorWeight
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.gymcheckin.app.data.UserProfileEntity
import com.gymcheckin.app.ui.theme.AppColors

data class OnboardingResult(
    val alturaMetros: Double?,
    val pesoKg: Double?,
    val idade: Int?,
    val genero: String,
    val nivelAtividade: String,
    val objetivoPrincipal: String
)

@Composable
fun OnboardingWizard(
    onComplete: (OnboardingResult) -> Unit,
    onSkip: () -> Unit
) {
    var step by remember { mutableIntStateOf(0) }

    var altura by remember { mutableStateOf("") }
    var peso by remember { mutableStateOf("") }
    var idade by remember { mutableStateOf("") }
    var genero by remember { mutableStateOf(UserProfileEntity.GENEROS.last()) }
    var nivelAtividade by remember { mutableStateOf("Moderado") }
    var objetivo by remember { mutableStateOf("Saúde geral") }

    fun buildResult() = OnboardingResult(
        alturaMetros = altura.replace(",", ".").toDoubleOrNull(),
        pesoKg = peso.replace(",", ".").toDoubleOrNull(),
        idade = idade.toIntOrNull(),
        genero = genero,
        nivelAtividade = nivelAtividade,
        objetivoPrincipal = objetivo
    )

    MaterialTheme(colorScheme = lightColorScheme(primary = AppColors.VioletDeep, background = AppColors.BgTop)) {
        Surface(modifier = Modifier.fillMaxSize(), color = AppColors.BgTop) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(AppColors.backgroundGradient)
                    .padding(22.dp)
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.fillMaxWidth()) {
                        repeat(2) { index ->
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(5.dp)
                                    .background(
                                        if (index <= step) AppColors.VioletDeep else AppColors.GlassBorder,
                                        RoundedCornerShape(4.dp)
                                    )
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(24.dp))

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .verticalScroll(rememberScrollState())
                    ) {
                        when (step) {
                            0 -> {
                                Icon(Icons.Outlined.Straighten, contentDescription = null, tint = AppColors.VioletDeep, modifier = Modifier.size(40.dp))
                                Spacer(modifier = Modifier.height(14.dp))
                                Text("Vamos calcular seu IMC?", style = MaterialTheme.typography.headlineSmall, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    "Isso ajuda a calcular sua hidratação recomendada e acompanhar sua evolução. Pode preencher agora ou depois na aba IMC.",
                                    color = AppColors.TextSecondary,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Spacer(modifier = Modifier.height(24.dp))
                                OutlinedTextField(
                                    value = altura,
                                    onValueChange = { altura = it },
                                    label = { Text("Altura em metros") },
                                    placeholder = { Text("Ex: 1.75") },
                                    leadingIcon = { Icon(Icons.Outlined.Straighten, contentDescription = null) },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                OutlinedTextField(
                                    value = peso,
                                    onValueChange = { peso = it },
                                    label = { Text("Peso em kg") },
                                    placeholder = { Text("Ex: 78") },
                                    leadingIcon = { Icon(Icons.Outlined.MonitorWeight, contentDescription = null) },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                                )
                            }

                            1 -> {
                                Icon(Icons.Outlined.Cake, contentDescription = null, tint = AppColors.VioletDeep, modifier = Modifier.size(40.dp))
                                Spacer(modifier = Modifier.height(14.dp))
                                Text("Conte um pouco sobre você", style = MaterialTheme.typography.headlineSmall, color = AppColors.TextPrimary, fontWeight = FontWeight.Bold)
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    "Usamos isso para personalizar recomendações. Também pode preencher depois no Perfil.",
                                    color = AppColors.TextSecondary,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Spacer(modifier = Modifier.height(24.dp))
                                OutlinedTextField(
                                    value = idade,
                                    onValueChange = { idade = it },
                                    label = { Text("Idade") },
                                    leadingIcon = { Icon(Icons.Outlined.Cake, contentDescription = null) },
                                    modifier = Modifier.fillMaxWidth(),
                                    singleLine = true,
                                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                Text("Gênero", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                                Spacer(modifier = Modifier.height(6.dp))
                                WizardChipRow(UserProfileEntity.GENEROS, genero) { genero = it }
                                Spacer(modifier = Modifier.height(16.dp))
                                Text("Nível de atividade", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                                Spacer(modifier = Modifier.height(6.dp))
                                WizardChipRow(UserProfileEntity.NIVEIS_ATIVIDADE, nivelAtividade) { nivelAtividade = it }
                                Spacer(modifier = Modifier.height(16.dp))
                                Text("Objetivo principal", color = AppColors.TextSecondary, style = MaterialTheme.typography.bodySmall)
                                Spacer(modifier = Modifier.height(6.dp))
                                WizardChipRow(UserProfileEntity.OBJETIVOS, objetivo) { objetivo = it }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                        OutlinedButton(
                            onClick = onSkip,
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(16.dp)
                        ) { Text("Pular por agora") }

                        Button(
                            onClick = {
                                if (step == 0) {
                                    step = 1
                                } else {
                                    onComplete(buildResult())
                                }
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = AppColors.VioletDeep)
                        ) {
                            if (step == 1) {
                                Icon(Icons.Outlined.CheckCircle, contentDescription = null, tint = androidx.compose.ui.graphics.Color.White)
                                Spacer(modifier = Modifier.width(6.dp))
                            }
                            Text(if (step == 0) "Continuar" else "Concluir", color = androidx.compose.ui.graphics.Color.White)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(androidx.compose.foundation.layout.ExperimentalLayoutApi::class)
@Composable
private fun WizardChipRow(options: List<String>, selected: String, onSelect: (String) -> Unit) {
    androidx.compose.foundation.layout.FlowRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        options.forEach { option ->
            val isSelected = option == selected
            Box(
                modifier = Modifier
                    .clickable { onSelect(option) }
                    .background(
                        if (isSelected) AppColors.VioletDeep else AppColors.GlassSoft,
                        RoundedCornerShape(14.dp)
                    )
                    .padding(horizontal = 14.dp, vertical = 9.dp)
            ) {
                Text(
                    option,
                    color = if (isSelected) androidx.compose.ui.graphics.Color.White else AppColors.TextPrimary,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
