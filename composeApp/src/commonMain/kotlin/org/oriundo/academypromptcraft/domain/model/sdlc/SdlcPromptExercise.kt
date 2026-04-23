package org.oriundo.academypromptcraft.domain.model.sdlc

data class SdlcPromptExercise(
    val phaseId: SdlcPhaseId,
    val title: String,
    val scenario: String,
    val objective: String,
    val templateBase: String,
    val variables: List<String>,
    val evaluationCriteria: List<String>,
    val exampleSolution: String,
    val skill: String
)