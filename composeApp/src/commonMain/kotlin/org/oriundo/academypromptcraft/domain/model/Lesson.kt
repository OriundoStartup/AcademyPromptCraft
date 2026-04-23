package org.oriundo.academypromptcraft.domain.model

data class Lesson(
    val id: String,
    val order: Int,
    val title: String,
    val type: LessonType,
    val durationMinutes: Int,
    val content: String,
    val promptTemplate: String? = null,
    val isCompleted: Boolean = false
)

enum class LessonType {
    VIDEO,
    READING,
    PROMPT_LAB,
    CODING_CHALLENGE,
    QUIZ
}