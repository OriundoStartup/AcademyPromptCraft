package org.oriundo.academypromptcraft.ui.courses

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.data.fake.FakeDataSource
import org.oriundo.academypromptcraft.domain.model.Course
import org.oriundo.academypromptcraft.domain.model.User
import org.oriundo.academypromptcraft.ui.components.CourseCard
import org.oriundo.academypromptcraft.ui.components.SidebarNav
import org.oriundo.academypromptcraft.ui.dashboard.DashboardState
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun MyCoursesScreen(
    state: DashboardState,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("En progreso", "Completados", "Guardados")

    val enrolledCourses = state.enrolledCourses
    val completedCourses = emptyList<Course>() // Placeholder
    val savedCourses = state.recommendedCourses

    Row(modifier = modifier.fillMaxSize()) {
        SidebarNav(user = state.user, currentRoute = "my_courses", onNavigate = { onNavigate(it.route) })

        Column(modifier = Modifier.weight(1f).padding(24.dp), verticalArrangement = Arrangement.spacedBy(24.dp)) {
            Text("Mis Cursos", color = AppColors.TextPrimary, fontSize = 28.sp, fontWeight = FontWeight.Bold)

            // Tabs
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                tabs.forEachIndexed { index, tab ->
                    val isSelected = selectedTab == index
                    Box(
                        modifier = Modifier
                            .background(if (isSelected) AppColors.PrimaryPurple.copy(alpha = 0.15f) else AppColors.SurfaceCard, RoundedCornerShape(20.dp))
                            .clickable { selectedTab = index }
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(tab, color = if (isSelected) AppColors.PrimaryViolet else AppColors.TextSecondary, fontSize = 13.sp, fontWeight = FontWeight.Medium)
                    }
                }
            }

            // Content
            LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                val coursesToShow = when (selectedTab) {
                    0 -> enrolledCourses
                    1 -> completedCourses
                    else -> savedCourses
                }

                if (coursesToShow.isEmpty()) {
                    item {
                        Box(modifier = Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center) {
                            Text(
                                text = when (selectedTab) {
                                    0 -> "No tienes cursos en progreso"
                                    1 -> "No has completado ningún curso"
                                    else -> "No tienes cursos guardados"
                                },
                                color = AppColors.TextSecondary, fontSize = 16.sp
                            )
                        }
                    }
                } else {
                    items(coursesToShow) { course ->
                        CourseRowCard(course = course, onClick = { onNavigate("course/${course.id}") })
                    }
                }
            }
        }
    }
}

@Composable
private fun CourseRowCard(course: Course, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(AppColors.SurfaceCard, RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Thumbnail placeholder
        Box(modifier = Modifier.size(100.dp, 80.dp).background(AppColors.PrimaryPurple.copy(alpha = 0.2f), RoundedCornerShape(8.dp)), contentAlignment = Alignment.Center) {
            Text(course.title.take(2).uppercase(), color = AppColors.PrimaryViolet, fontWeight = FontWeight.Bold, fontSize = 20.sp)
        }

        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(course.title, color = AppColors.TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Text(course.route.name, color = AppColors.PrimaryViolet, fontSize = 11.sp)
            LinearProgressIndicator(progress = { 0.3f }, modifier = Modifier.fillMaxWidth().height(4.dp), color = AppColors.PrimaryPurple, trackColor = AppColors.BorderSubtle)
            Text("30% completado", color = AppColors.TextSecondary, fontSize = 12.sp)
        }

        Button(onClick = onClick, colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple), shape = RoundedCornerShape(8.dp)) {
            Text("Continuar", fontSize = 13.sp)
        }
    }
}