package org.oriundo.academypromptcraft.domain.model.sdlc

data class PhaseLearningContent(
    val phaseId: SdlcPhaseId,
    val title: String,
    val subtitle: String,
    val description: String,
    val learningObjectives: List<String>,
    val keyConcepts: List<KeyConcept>,
    val bestPractices: List<BestPractice>,
    val tips: List<String>,
    val commonMistakes: List<CommonMistake>,
    val furtherReading: List<ReadingResource>
)

data class KeyConcept(
    val title: String,
    val description: String,
    val example: String? = null
)

data class BestPractice(
    val title: String,
    val description: String,
    val whyItMatters: String
)

data class CommonMistake(
    val mistake: String,
    val correctApproach: String,
    val consequences: String
)

data class ReadingResource(
    val title: String,
    val url: String,
    val type: ResourceType
)

enum class ResourceType {
    ARTICLE,
    VIDEO,
    GUIDE,
    TOOL,
    BOOK
}