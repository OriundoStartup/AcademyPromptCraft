package org.oriundo.academypromptcraft.ui.promptstudio

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.domain.model.PromptCategory
import org.oriundo.academypromptcraft.domain.model.PromptTemplate
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun PromptStudioScreen(
    state: PromptStudioState,
    onSelectTemplate: (PromptTemplate) -> Unit,
    onUpdateVariable: (String, String) -> Unit,
    onBuildPrompt: () -> Unit,
    onSetSearchQuery: (String) -> Unit,
    onSetCategory: (PromptCategory?) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxSize()
            .background(AppColors.BackgroundDark)
    ) {
        // LEFT PANEL - Template library
        Column(
            modifier = Modifier
                .width(300.dp)
                .fillMaxHeight()
                .background(AppColors.SurfaceDark)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Biblioteca de Prompts",
                color = AppColors.TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold
            )

            // Search
            OutlinedTextField(
                value = state.searchQuery,
                onValueChange = onSetSearchQuery,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Buscar...", color = AppColors.TextSecondary) },
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = AppColors.PrimaryPurple,
                    unfocusedBorderColor = AppColors.BorderCard
                ),
                shape = RoundedCornerShape(8.dp)
            )

            // Category chips
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CategoryChip("ALL", null, state.selectedCategory == null) { onSetCategory(null) }
                CategoryChip("ARQ", PromptCategory.ARCHITECTURE, state.selectedCategory == PromptCategory.ARCHITECTURE) { onSetCategory(PromptCategory.ARCHITECTURE) }
                CategoryChip("UI", PromptCategory.UI_DESIGN, state.selectedCategory == PromptCategory.UI_DESIGN) { onSetCategory(PromptCategory.UI_DESIGN) }
            }
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CategoryChip("TEST", PromptCategory.TESTING, state.selectedCategory == PromptCategory.TESTING) { onSetCategory(PromptCategory.TESTING) }
                CategoryChip("DBG", PromptCategory.DEBUGGING, state.selectedCategory == PromptCategory.DEBUGGING) { onSetCategory(PromptCategory.DEBUGGING) }
            }

            // Template list
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.templates) { template ->
                    TemplateListItem(
                        template = template,
                        isSelected = state.selectedTemplate == template,
                        onClick = { onSelectTemplate(template) }
                    )
                }
            }
        }

        // CENTER PANEL - Prompt builder
        Column(
            modifier = Modifier
                .weight(1f)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            state.selectedTemplate?.let { template ->
                Text(
                    text = template.title,
                    color = AppColors.TextPrimary,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = template.userPromptTemplate,
                    color = AppColors.TextSecondary,
                    fontSize = 14.sp
                )

                // Variables
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    template.variables.forEach { variable ->
                        Column {
                            Text(
                                text = variable,
                                color = AppColors.TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Medium
                            )
                            OutlinedTextField(
                                value = state.variableValues[variable] ?: "",
                                onValueChange = { value -> onUpdateVariable(variable, value) },
                                modifier = Modifier.fillMaxWidth(),
                                placeholder = { Text("Escribe $variable", color = AppColors.TextSecondary) },
                                singleLine = true,
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = AppColors.PrimaryPurple,
                                    unfocusedBorderColor = AppColors.BorderCard
                                ),
                                shape = RoundedCornerShape(8.dp)
                            )
                        }
                    }
                }

                // Build button
                Button(
                    onClick = onBuildPrompt,
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple)
                ) {
                    Text("Construir Prompt →", color = AppColors.TextPrimary, fontWeight = FontWeight.Medium)
                }

                // Output
                state.builtPrompt.takeIf { it.isNotBlank() }?.let { output ->
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text("Prompt generado:", color = AppColors.TextSecondary, fontSize = 12.sp)
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(AppColors.SurfaceDark, RoundedCornerShape(8.dp))
                                .border(1.dp, AppColors.BorderCard, RoundedCornerShape(8.dp))
                                .padding(16.dp)
                        ) {
                            Text(
                                text = output,
                                color = AppColors.TextPrimary,
                                fontSize = 13.sp,
                                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                            )
                        }
                    }
                }
            } ?: run {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "Selecciona una plantilla para comenzar",
                        color = AppColors.TextSecondary,
                        fontSize = 16.sp
                    )
                }
            }
        }

        // RIGHT PANEL - Example output
        Column(
            modifier = Modifier
                .width(280.dp)
                .fillMaxHeight()
                .background(AppColors.SurfaceDark)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "Ejemplo de resultado",
                color = AppColors.TextPrimary,
                fontSize = 16.sp,
                fontWeight = FontWeight.SemiBold
            )

            state.selectedTemplate?.let { template ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                ) {
                    Text(
                        text = template.exampleOutput,
                        color = AppColors.TextSecondary,
                        fontSize = 13.sp,
                        fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
                    )
                }
            }

            // Tip card
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AppColors.SurfaceCard, RoundedCornerShape(8.dp))
                    .padding(12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("💡", fontSize = 16.sp)
                Text(
                    text = "Skill: ${state.selectedTemplate?.skill ?: ""}",
                    color = AppColors.PrimaryViolet,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = "Usa este prompt como base y personalízalo según tu contexto específico.",
                    color = AppColors.TextSecondary,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
private fun CategoryChip(
    label: String,
    category: PromptCategory?,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .background(
                if (isSelected) AppColors.PrimaryPurple.copy(alpha = 0.15f) else AppColors.SurfaceCard,
                RoundedCornerShape(16.dp)
            )
            .then(
                if (isSelected) Modifier.border(1.dp, AppColors.PrimaryPurple, RoundedCornerShape(16.dp))
                else Modifier
            )
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {
        Text(
            text = label,
            color = if (isSelected) AppColors.PrimaryViolet else AppColors.TextSecondary,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun TemplateListItem(
    template: PromptTemplate,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .then(
                if (isSelected) {
                    Modifier
                        .background(AppColors.PrimaryPurple.copy(alpha = 0.1f), RoundedCornerShape(8.dp))
                        .border(1.dp, AppColors.PrimaryPurple, RoundedCornerShape(8.dp))
                } else Modifier
            )
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = template.title,
            color = AppColors.TextPrimary,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = template.category.name,
                color = AppColors.PrimaryViolet,
                fontSize = 10.sp
            )
            Text(
                text = "| ${template.skill}",
                color = AppColors.TextSecondary,
                fontSize = 10.sp,
                fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace
            )
        }
    }
}