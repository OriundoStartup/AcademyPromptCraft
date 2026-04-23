package org.oriundo.academypromptcraft.ui.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.domain.model.Course
import org.oriundo.academypromptcraft.domain.model.User
import org.oriundo.academypromptcraft.ui.components.SidebarNav
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val user = state.user

    if (user == null) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Usuario no encontrado", color = AppColors.TextSecondary)
        }
        return
    }

    Row(modifier = modifier.fillMaxSize()) {
        SidebarNav(
            user = user,
            currentRoute = "profile",
            onNavigate = { route -> onNavigate(route.route) }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Header
            ProfileHeader(user = user)

            // Stats row
            StatsRow(
                completedLessons = state.completedLessonsCount,
                totalHours = state.totalHours,
                streak = state.currentStreak,
                coursesEnrolled = state.enrolledCourses.size
            )

            // Courses section
            if (state.enrolledCourses.isNotEmpty()) {
                Text(
                    text = "Mis cursos",
                    color = AppColors.TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )

                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    state.enrolledCourses.forEach { course ->
                        CourseProgressCard(
                            course = course,
                            onClick = { onNavigate("course/${course.id}") }
                        )
                    }
                }
            }

            // Settings section
            SettingsSection()

            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
private fun ProfileHeader(user: User) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(AppColors.PrimaryPurple, AppColors.AccentIndigo)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = user.name.take(2).uppercase(),
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = user.name,
                        color = AppColors.TextPrimary,
                        fontSize = 22.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                    Text(
                        text = user.email,
                        color = AppColors.TextSecondary,
                        fontSize = 14.sp
                    )
                }
            }

            OutlinedButton(
                onClick = { },
                border = androidx.compose.foundation.BorderStroke(1.dp, AppColors.BorderCard),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Editar perfil", color = AppColors.TextSecondary, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun StatsRow(
    completedLessons: Int,
    totalHours: Int,
    streak: Int,
    coursesEnrolled: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        StatCard(
            modifier = Modifier.weight(1f),
            value = completedLessons.toString(),
            label = "Lecciones",
            icon = "✓"
        )
        StatCard(
            modifier = Modifier.weight(1f),
            value = "${totalHours}h",
            label = "Aprendizaje",
            icon = "⏱"
        )
        StatCard(
            modifier = Modifier.weight(1f),
            value = "$streak",
            label = "Días racha",
            icon = "🔥"
        )
        StatCard(
            modifier = Modifier.weight(1f),
            value = coursesEnrolled.toString(),
            label = "Cursos",
            icon = "📚"
        )
    }
}

@Composable
private fun StatCard(
    modifier: Modifier = Modifier,
    value: String,
    label: String,
    icon: String
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = icon, fontSize = 20.sp)
            Text(
                text = value,
                color = AppColors.TextPrimary,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                color = AppColors.TextSecondary,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
private fun CourseProgressCard(
    course: Course,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(4.dp), modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = when (course.route) {
                            org.oriundo.academypromptcraft.domain.model.CourseRoute.FOUNDATIONS -> "🧱"
                            org.oriundo.academypromptcraft.domain.model.CourseRoute.DEVELOPMENT -> "⚡"
                            org.oriundo.academypromptcraft.domain.model.CourseRoute.PRODUCTION -> "🚀"
                        },
                        fontSize = 18.sp
                    )
                    Text(
                        text = course.title,
                        color = AppColors.TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "${course.modules.size} módulos",
                        color = AppColors.TextSecondary,
                        fontSize = 12.sp
                    )
                    Text(
                        text = "•",
                        color = AppColors.TextSecondary,
                        fontSize = 12.sp
                    )
                    Text(
                        text = "${course.durationMinutes / 60}h",
                        color = AppColors.TextSecondary,
                        fontSize = 12.sp
                    )
                }
            }

            Column(horizontalAlignment = Alignment.End, verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = "35%",
                    color = AppColors.PrimaryViolet,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Box(
                    modifier = Modifier
                        .width(80.dp)
                        .height(4.dp)
                        .background(AppColors.BorderCard, RoundedCornerShape(2.dp))
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(0.35f)
                            .height(4.dp)
                            .background(AppColors.PrimaryPurple, RoundedCornerShape(2.dp))
                    )
                }
            }
        }
    }
}

@Composable
private fun SettingsSection() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = AppColors.SurfaceCard),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("⚙️", fontSize = 18.sp)
                    Text(
                        text = "Configuración",
                        color = AppColors.TextPrimary,
                        fontSize = 15.sp
                    )
                }
                Text("→", color = AppColors.TextSecondary, fontSize = 14.sp)
            }

            HorizontalDivider(color = AppColors.BorderCard)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("🔔", fontSize = 18.sp)
                    Text(
                        text = "Notificaciones",
                        color = AppColors.TextPrimary,
                        fontSize = 15.sp
                    )
                }
                Text("→", color = AppColors.TextSecondary, fontSize = 14.sp)
            }

            HorizontalDivider(color = AppColors.BorderCard)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("❓", fontSize = 18.sp)
                    Text(
                        text = "Ayuda y soporte",
                        color = AppColors.TextPrimary,
                        fontSize = 15.sp
                    )
                }
                Text("→", color = AppColors.TextSecondary, fontSize = 14.sp)
            }

            HorizontalDivider(color = AppColors.BorderCard)

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { }
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("📤", fontSize = 18.sp)
                    Text(
                        text = "Cerrar sesión",
                        color = AppColors.TextSecondary,
                        fontSize = 15.sp
                    )
                }
            }
        }
    }
}