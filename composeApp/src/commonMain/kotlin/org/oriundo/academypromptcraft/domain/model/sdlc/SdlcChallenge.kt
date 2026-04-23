package org.oriundo.academypromptcraft.domain.model.sdlc

enum class ChallengeType {
    DECISION,
    PROMPT_WRITE,
    BUG_FIND,
    PRIORITIZE,
    FILL_BLANK,
    REVIEW_CODE
}

data class SdlcChallenge(
    val id: String,
    val type: ChallengeType,
    val title: String,
    val scenario: String,
    val options: List<ChallengeOption> = emptyList(),
    val correctAnswer: String = "",
    val consequence: ChallengeConsequence,
    val hint: String,
    val xpReward: Int
)

data class ChallengeOption(
    val id: String,
    val text: String,
    val isCorrect: Boolean,
    val consequenceText: String,
    val consequenceType: ConsequenceType
)

enum class ConsequenceType { SUCCESS, WARNING, CRITICAL_FAIL }

data class ChallengeConsequence(
    val type: ConsequenceType,
    val title: String,
    val description: String,
    val projectHealthDelta: Int,
    val timelineImpact: String,
    val learnNote: String
)