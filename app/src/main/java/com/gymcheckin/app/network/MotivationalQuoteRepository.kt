package com.gymcheckin.app.network

import java.time.LocalDate

/**
 * Dica diária de alimentação saudável exibida no topo do dashboard.
 * Roda por uma lista local (uma por dia do ano, sempre a mesma dica em cada
 * dia, alternando conforme o dia muda) para garantir conteúdo sempre
 * relevante ao contexto de treino/dieta, sem depender de uma API externa
 * genérica de citações motivacionais.
 */
object MotivationalQuoteRepository {

    private val healthyDietTips = listOf(
        "Comece o dia com proteína: ovos, iogurte ou queijo ajudam a manter a saciedade até o almoço.",
        "Troque refrigerante por água com limão — menos açúcar, mais hidratação.",
        "Inclua uma fonte de fibra em cada refeição: verduras, legumes ou grãos integrais.",
        "Coma devagar e mastigue bem: seu cérebro leva ~20 minutos para perceber a saciedade.",
        "Prefira gorduras boas: azeite, abacate e castanhas ajudam a saúde do coração.",
        "Planeje as refeições da semana — menos decisão de última hora, menos ultraprocessado.",
        "Proteína em toda refeição ajuda a preservar massa muscular durante o emagrecimento.",
        "Evite pular refeições: isso costuma levar a exageros mais tarde no dia.",
        "Leia rótulos: prefira alimentos com poucos ingredientes reconhecíveis.",
        "Frutas inteiras saciam mais que sucos — e têm mais fibra.",
        "Beba água antes das refeições; às vezes sede é confundida com fome.",
        "Congele porções prontas e saudáveis para os dias corridos da semana.",
        "Reduza o açúcar aos poucos — o paladar se adapta em poucas semanas.",
        "Verduras escuras (couve, espinafre, brócolis) são ótimas fontes de ferro e vitaminas.",
        "Café da manhã com proteína e fibra reduz a vontade de doce à tarde.",
        "Troque frituras por assados ou grelhados sempre que possível.",
        "Carboidratos não são vilões: prefira os integrais para mais energia e saciedade.",
        "Tempere com ervas e especiarias para reduzir a necessidade de sal.",
        "Hidrate-se ao longo do dia, não só durante o treino.",
        "Prepare o prato com metade de vegetais, um quarto de proteína e um quarto de carboidrato.",
        "Snacks saudáveis por perto (frutas, castanhas) evitam recorrer a ultraprocessados.",
        "Durma bem: a privação de sono aumenta a fome e a vontade de doces no dia seguinte.",
        "Alimentação saudável é constância, não perfeição — um dia fora da dieta não anula o progresso."
    )

    /** Suspend por compatibilidade com o chamador (LaunchedEffect), mas roda localmente. */
    suspend fun quoteForToday(): String = fallbackQuoteForToday()

    fun fallbackQuoteForToday(): String {
        val index = Math.floorMod(LocalDate.now().dayOfYear - 1, healthyDietTips.size)
        return healthyDietTips[index]
    }

    private val checkinCelebrations = listOf(
        "Mais um dia na conta! Sua consistência é o que constrói resultado.",
        "Check-in registrado! Você está mais perto do seu objetivo.",
        "Mandou bem! Cada treino é um tijolo na construção do seu resultado.",
        "Presença confirmada! Isso é disciplina em ação.",
        "Show de bola! Seu eu do futuro agradece esse check-in.",
        "Mais um passo! A consistência vale mais que a intensidade.",
        "Check-in feito! Você está escrevendo sua própria evolução.",
        "Aí sim! Isso é o que separa quem começa de quem conquista."
    )

    fun randomCheckinCelebration(): String = checkinCelebrations.random()
}
