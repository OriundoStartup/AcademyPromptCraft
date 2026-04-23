package org.oriundo.academypromptcraft.domain.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val avatarUrl: String? = null,
    val enrolledCourseIds: List<String> = emptyList(),
    val completedLessonIds: List<String> = emptyList(),
    val createdAt: Long = 0L
)