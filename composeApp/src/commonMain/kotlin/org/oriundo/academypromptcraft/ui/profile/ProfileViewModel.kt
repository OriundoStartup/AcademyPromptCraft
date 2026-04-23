package org.oriundo.academypromptcraft.ui.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.oriundo.academypromptcraft.data.fake.FakeDataSource
import org.oriundo.academypromptcraft.domain.model.Course
import org.oriundo.academypromptcraft.domain.model.User

data class ProfileUiState(
    val user: User? = null,
    val enrolledCourses: List<Course> = emptyList(),
    val completedCourses: List<Course> = emptyList(),
    val completedLessonsCount: Int = 0,
    val totalHours: Int = 0,
    val currentStreak: Int = 0,
    val isLoading: Boolean = false
)

class ProfileViewModel : ViewModel() {

    var state by mutableStateOf(ProfileUiState())
        private set

    init {
        loadProfile()
    }

    private fun loadProfile() {
        state = state.copy(isLoading = true)

        val user = FakeDataSource.currentUser
        val allCourses = FakeDataSource.courses

        val enrolledCourses = allCourses.filter { course ->
            user.enrolledCourseIds.contains(course.id)
        }

        val completedLessonsCount = user.completedLessonIds.size
        val estimatedHours = completedLessonsCount * 15 / 60

        val streak = (completedLessonsCount / 3).coerceAtMost(30)

        state = state.copy(
            user = user,
            enrolledCourses = enrolledCourses,
            completedCourses = emptyList(),
            completedLessonsCount = completedLessonsCount,
            totalHours = estimatedHours,
            currentStreak = streak,
            isLoading = false
        )
    }

    fun refresh() {
        loadProfile()
    }
}