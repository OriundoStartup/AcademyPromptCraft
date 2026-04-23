package org.oriundo.academypromptcraft.ui.dashboard

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.oriundo.academypromptcraft.data.fake.FakeDataSource
import org.oriundo.academypromptcraft.domain.model.Course
import org.oriundo.academypromptcraft.domain.model.Lesson
import org.oriundo.academypromptcraft.domain.model.User

data class DashboardState(
    val user: User? = null,
    val enrolledCourses: List<Course> = emptyList(),
    val recommendedCourses: List<Course> = emptyList(),
    val recentLessons: List<Lesson> = emptyList(),
    val progressPercent: Int = 0,
    val isLoading: Boolean = false
)

class DashboardViewModel : ViewModel() {

    var state by mutableStateOf(DashboardState())
        private set

    init {
        loadDashboard()
    }

    private fun loadDashboard() {
        state = state.copy(isLoading = true)

        val user = FakeDataSource.currentUser
        val allCourses = FakeDataSource.courses

        val enrolledCourses = allCourses.filter { course ->
            user.enrolledCourseIds.contains(course.id)
        }

        val allLessons = enrolledCourses.flatMap { it.modules.flatMap { module -> module.lessons } }
        val completedLessons = allLessons.filter { lesson -> user.completedLessonIds.contains(lesson.id) }
        val progressPercent = if (allLessons.isNotEmpty()) {
            (completedLessons.size * 100) / allLessons.size
        } else 0

        val recentLessons = allLessons
            .filter { user.completedLessonIds.contains(it.id) }
            .sortedByDescending { it.id }
            .take(3)

        val recommendedCourses = allCourses.filter { course ->
            !user.enrolledCourseIds.contains(course.id)
        }

        state = state.copy(
            user = user,
            enrolledCourses = enrolledCourses,
            recommendedCourses = recommendedCourses,
            recentLessons = recentLessons,
            progressPercent = progressPercent,
            isLoading = false
        )
    }

    fun refresh() {
        loadDashboard()
    }
}