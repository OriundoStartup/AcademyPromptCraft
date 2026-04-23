package org.oriundo.academypromptcraft.domain.model.sdlc

enum class SdlcPhaseId {
    REQUIREMENTS,
    DESIGN,
    IMPLEMENTATION,
    TESTING,
    DEPLOYMENT,
    MAINTENANCE,
    RETROSPECTIVE
}

data class SdlcPhase(
    val id: SdlcPhaseId,
    val order: Int,
    val title: String,
    val subtitle: String,
    val description: String,
    val icon: String,
    val accentColor: Long,
    val challenges: List<SdlcChallenge>,
    val promptLabExercise: SdlcPromptExercise,
    val completionCriteria: List<String>,
    val isUnlocked: Boolean = false,
    val isCompleted: Boolean = false,
    val score: Int = 0
)