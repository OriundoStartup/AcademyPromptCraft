package org.oriundo.academypromptcraft.ui.courses

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.data.fake.FakeDataSource
import org.oriundo.academypromptcraft.domain.model.Course
import org.oriundo.academypromptcraft.domain.model.CourseRoute
import org.oriundo.academypromptcraft.domain.model.Lesson
import org.oriundo.academypromptcraft.domain.model.LessonType
import org.oriundo.academypromptcraft.domain.model.Module
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun CourseDetailScreen(
    courseId: String,
    onBack: () -> Unit,
    onLessonClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val course = remember { FakeDataSource.getCourseById(courseId) }

    if (course == null) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Curso no encontrado", color = AppColors.TextSecondary)
        }
        return
    }

    val routeColor = when (course.route) {
        CourseRoute.FOUNDATIONS -> listOf(AppColors.PrimaryPurple, AppColors.AccentIndigo)
        CourseRoute.DEVELOPMENT -> listOf(Color(0xFF0F766E), Color(0xFF0D9488))
        CourseRoute.PRODUCTION -> listOf(Color(0xFF9333EA), Color(0xFF7C3AED))
    }

    Row(modifier = modifier.fillMaxSize().background(AppColors.BackgroundDark)) {
        // Left column
        Column(modifier = Modifier.width(280.dp).fillMaxHeight().background(AppColors.SurfaceDark).padding(20.dp), verticalArrangement = Arrangement.spacedBy(20.dp)) {
            // Back button
            Text("← Volver", color = AppColors.PrimaryViolet, fontSize = 14.sp, modifier = Modifier.clickable { onBack() })

            // Course Hero
            Box(modifier = Modifier.height(200.dp).fillMaxWidth().background(Brush.horizontalGradient(routeColor), RoundedCornerShape(12.dp)).padding(16.dp)) {
                Column(modifier = Modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.TopEnd) {
                        Text(course.level.name, color = Color.White, fontSize = 10.sp, modifier = Modifier.background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(4.dp)).padding(horizontal = 8.dp, vertical = 4.dp))
                    }
                    Text(course.title, color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }

            // Stats
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                StatChip("${course.durationMinutes / 60}h")
                StatChip("${course.modules.size} módulos")
                StatChip("${course.modules.sumOf { it.lessons.size }} lecciones")
            }

            // Description
            Text(course.description, color = AppColors.TextSecondary, fontSize = 14.sp, lineHeight = 22.sp)

            // Enroll button
            Button(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Continuar curso", fontWeight = FontWeight.Medium)
            }

            // Tags
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                course.tags.forEach { tag ->
                    Text(tag, color = AppColors.TextSecondary, fontSize = 11.sp, modifier = Modifier.background(AppColors.SurfaceCard, RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 4.dp))
                }
            }
        }

        // Right column - Modules
        LazyColumn(modifier = Modifier.weight(1f).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            item { Text("Contenido del curso", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold) }

            items(course.modules) { module ->
                ModuleAccordion(module = module, onLessonClick = onLessonClick)
            }
        }
    }
}

@Composable
private fun StatChip(text: String) {
    Text(text, color = AppColors.TextSecondary, fontSize = 12.sp, modifier = Modifier.background(AppColors.SurfaceCard, RoundedCornerShape(8.dp)).padding(horizontal = 12.dp, vertical = 6.dp))
}

@Composable
private fun ModuleAccordion(module: Module, onLessonClick: (String) -> Unit) {
    var expanded by remember { mutableStateOf(false) }

    Column {
        Row(
            modifier = Modifier.fillMaxWidth().background(AppColors.SurfaceCard, RoundedCornerShape(8.dp)).clickable { expanded = !expanded }.padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(28.dp).background(AppColors.PrimaryPurple.copy(alpha = 0.2f), RoundedCornerShape(14.dp)), contentAlignment = Alignment.Center) {
                    Text("${module.order}", color = AppColors.PrimaryViolet, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
                Column {
                    Text(module.title, color = AppColors.TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                    Text("${module.lessons.size} lecciones", color = AppColors.TextSecondary, fontSize = 12.sp)
                }
            }
            Text(if (expanded) "▲" else "▼", color = AppColors.TextSecondary, fontSize = 12.sp)
        }

        AnimatedVisibility(expanded) {
            Column(modifier = Modifier.padding(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                module.lessons.forEach { lesson ->
                    LessonRow(lesson = lesson, onClick = { onLessonClick(lesson.id) })
                }
            }
        }
    }
}

@Composable
private fun LessonRow(lesson: Lesson, onClick: () -> Unit) {
    val icon = when (lesson.type) {
        LessonType.VIDEO -> "▶"
        LessonType.READING -> "📖"
        LessonType.PROMPT_LAB -> "⚡"
        LessonType.CODING_CHALLENGE -> "💻"
        LessonType.QUIZ -> "❓"
    }

    Row(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick).padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(icon, fontSize = 14.sp)
            Text(lesson.title, color = AppColors.TextPrimary, fontSize = 13.sp)
        }
        Text("${lesson.durationMinutes}min", color = AppColors.TextSecondary, fontSize = 12.sp)
    }
}