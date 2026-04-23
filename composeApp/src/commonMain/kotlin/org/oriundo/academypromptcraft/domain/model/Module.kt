package org.oriundo.academypromptcraft.domain.model

data class Module(
    val id: String,
    val order: Int,
    val title: String,
    val description: String,
    val lessons: List<Lesson>,
    val isLocked: Boolean = true
)