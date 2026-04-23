package org.oriundo.academypromptcraft.domain.model.sdlc

data class SdlcProject(
    val id: String,
    val name: String,
    val description: String,
    val industry: String,
    val stack: String,
    val teamSize: Int,
    val budgetLabel: String,
    val phases: List<SdlcPhase>,
    val currentPhaseIndex: Int = 0,
    val projectHealth: Int = 100,
    val totalXp: Int = 0,
    val decisions: List<DecisionRecord> = emptyList()
)

data class DecisionRecord(
    val phaseId: SdlcPhaseId,
    val challengeId: String,
    val choiceId: String,
    val wasCorrect: Boolean,
    val consequenceType: ConsequenceType,
    val xpEarned: Int,
    val timestamp: Long
)