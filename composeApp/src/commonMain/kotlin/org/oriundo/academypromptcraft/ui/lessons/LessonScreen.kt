package org.oriundo.academypromptcraft.ui.lessons

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.data.fake.FakeDataSource
import org.oriundo.academypromptcraft.domain.model.Lesson
import org.oriundo.academypromptcraft.domain.model.LessonType
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun LessonScreen(
    lessonId: String,
    onBack: () -> Unit,
    onNavigate: (Any) -> Unit,
    modifier: Modifier = Modifier
) {
    val lesson = remember { FakeDataSource.getLessonById(lessonId) }

    if (lesson == null) {
        Box(modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Lección no encontrada", color = AppColors.TextSecondary)
        }
        return
    }

    Row(modifier = modifier.fillMaxSize().background(AppColors.BackgroundDark)) {
        // Left sidebar - Lesson list
        Column(modifier = Modifier.width(280.dp).fillMaxHeight().background(AppColors.SurfaceDark).padding(16.dp)) {
            Text("← Volver", color = AppColors.PrimaryViolet, fontSize = 14.sp, modifier = Modifier.clickable { onBack() }.padding(bottom = 16.dp))

            val allLessons = FakeDataSource.getLessonById(lessonId)?.let { currentLesson ->
                FakeDataSource.getModulesForCourse("course-foundations-001").flatMap { it.lessons }
            } ?: emptyList()

            LazyColumn(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                items(allLessons) { l ->
                    val isSelected = l.id == lessonId
                    Row(
                        modifier = Modifier.fillMaxWidth().background(
                            if (isSelected) AppColors.PrimaryPurple.copy(alpha = 0.1f) else AppColors.SurfaceDark
                        ).padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(if (l.isCompleted) "✓" else "○", color = if (l.isCompleted) AppColors.PrimaryViolet else AppColors.TextSecondary, fontSize = 12.sp)
                        Text(l.title, color = if (isSelected) AppColors.TextPrimary else AppColors.TextSecondary, fontSize = 12.sp)
                    }
                }
            }
        }

        // Main content
        Column(modifier = Modifier.weight(1f).padding(24.dp)) {
            // Header
            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column {
                    Text(lesson.title, color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Lección ${lesson.order} · ${lesson.durationMinutes} min", color = AppColors.TextSecondary, fontSize = 14.sp)
                }
                Text(lesson.type.name, color = AppColors.PrimaryViolet, fontSize = 12.sp, modifier = Modifier.background(AppColors.PrimaryPurple.copy(alpha = 0.1f), RoundedCornerShape(4.dp)).padding(horizontal = 8.dp, vertical = 4.dp))
            }

            // Content based on type
            when (lesson.type) {
                LessonType.VIDEO -> VideoContent(lesson)
                LessonType.READING -> ReadingContent(lesson)
                LessonType.PROMPT_LAB -> PromptLabContent(lesson)
                LessonType.CODING_CHALLENGE -> CodingContent(lesson)
                LessonType.QUIZ -> QuizContent(lesson)
            }
        }

        // Right panel - Notes
        Column(modifier = Modifier.width(260.dp).fillMaxHeight().background(AppColors.SurfaceDark).padding(16.dp)) {
            Text("Mis notas", color = AppColors.TextPrimary, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(12.dp))
            var noteText by remember { mutableStateOf("") }
            OutlinedTextField(
                value = noteText,
                onValueChange = { noteText = it },
                modifier = Modifier.fillMaxSize(),
                placeholder = { Text("Escribe tus notas...", color = AppColors.TextSecondary, fontSize = 12.sp) },
                colors = OutlinedTextFieldDefaults.colors(unfocusedBorderColor = AppColors.BorderCard),
                shape = RoundedCornerShape(8.dp)
            )
            Text("Guardado", color = AppColors.TextSecondary, fontSize = 11.sp, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

@Composable
private fun VideoContent(lesson: Lesson) {
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Box(modifier = Modifier.fillMaxWidth().height(380.dp).background(AppColors.SurfaceCard, RoundedCornerShape(12.dp)).border(1.dp, AppColors.BorderCard, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(modifier = Modifier.size(64.dp).background(AppColors.PrimaryPurple, RoundedCornerShape(32.dp)), contentAlignment = Alignment.Center) {
                    Text("▶", color = AppColors.TextPrimary, fontSize = 24.sp)
                }
                Spacer(modifier = Modifier.height(16.dp))
                Text("Reproducir video", color = AppColors.TextPrimary, fontSize = 16.sp)
                Text("${lesson.durationMinutes} minutos", color = AppColors.TextSecondary, fontSize = 12.sp)
            }
        }
        Text(lesson.content, color = AppColors.TextSecondary, fontSize = 15.sp, lineHeight = 26.sp)
    }
}

@Composable
private fun ReadingContent(lesson: Lesson) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(lesson.content, color = AppColors.TextSecondary, fontSize = 15.sp, lineHeight = 26.sp, modifier = Modifier.fillMaxWidth(0.7f))
    }
}

@Composable
private fun PromptLabContent(lesson: Lesson) {
    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
        // Header card
        Column(modifier = Modifier.fillMaxWidth().background(AppColors.SurfaceCard, RoundedCornerShape(12.dp)).border(1.dp, AppColors.BorderCard, RoundedCornerShape(12.dp)).padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("PROMPT LAB", color = AppColors.PrimaryViolet, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(lesson.title, color = AppColors.TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.SemiBold)
            Text("Construye un prompt efectivo para esta lección", color = AppColors.TextSecondary, fontSize = 14.sp)
        }

        // Context step
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Tu contexto de proyecto", color = AppColors.TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.Medium)
            var context by remember { mutableStateOf("") }
            OutlinedTextField(value = context, onValueChange = { context = it }, modifier = Modifier.fillMaxWidth().height(120.dp), placeholder = { Text("Describe brevemente tu proyecto...", color = AppColors.TextSecondary) }, shape = RoundedCornerShape(8.dp))
        }

        // Template
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Template base", color = AppColors.TextSecondary, fontSize = 11.sp, fontWeight = FontWeight.Medium)
            lesson.promptTemplate?.let { template ->
                Box(modifier = Modifier.fillMaxWidth().background(AppColors.SurfaceDark, RoundedCornerShape(8.dp)).padding(16.dp)) {
                    Text(template, color = AppColors.TextPrimary, fontSize = 13.sp)
                }
            }
        }

        // Build button
        Button(
            onClick = { /* TODO */ },
            modifier = Modifier.fillMaxWidth().height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Construir mi prompt →", fontWeight = FontWeight.Medium)
        }
    }
}

@Composable
private fun CodingContent(lesson: Lesson) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text(lesson.content, color = AppColors.TextSecondary, fontSize = 15.sp)
        Box(modifier = Modifier.fillMaxWidth().height(300.dp).background(AppColors.SurfaceDark, RoundedCornerShape(8.dp)).padding(16.dp)) {
            Text("// Tu código aquí...", color = AppColors.TextSecondary, fontSize = 13.sp)
        }
        Button(
            onClick = { /* TODO */ },
            modifier = Modifier.height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Ejecutar código")
        }
    }
}

@Composable
private fun QuizContent(lesson: Lesson) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Pregunta de evaluación", color = AppColors.PrimaryViolet, fontSize = 11.sp)
        Text(lesson.content, color = AppColors.TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Medium)
        
        val options = listOf("Opción A", "Opción B", "Opción C", "Opción D")
        options.forEach { option ->
            Row(modifier = Modifier.fillMaxWidth().background(AppColors.SurfaceCard, RoundedCornerShape(8.dp)).padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = false, onClick = { }, colors = RadioButtonDefaults.colors(selectedColor = AppColors.PrimaryPurple))
                Text(option, color = AppColors.TextPrimary, fontSize = 14.sp)
            }
        }

        Button(
            onClick = { /* TODO */ },
            modifier = Modifier.height(48.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple),
            shape = RoundedCornerShape(10.dp)
        ) {
            Text("Verificar respuesta")
        }
    }
}