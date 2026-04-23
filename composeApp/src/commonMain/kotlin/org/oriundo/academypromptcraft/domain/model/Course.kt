package org.oriundo.academypromptcraft.domain.model

data class Course(
    val id: String,
    val title: String,
    val description: String,
    val route: CourseRoute,
    val modules: List<Module>,
    val durationMinutes: Int,
    val level: Level,
    val tags: List<String> = emptyList()
)

enum class CourseRoute {
    FOUNDATIONS,
    DEVELOPMENT,
    PRODUCTION
}

enum class Level {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}