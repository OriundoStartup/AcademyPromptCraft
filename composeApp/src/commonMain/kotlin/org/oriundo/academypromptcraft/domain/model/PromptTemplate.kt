package org.oriundo.academypromptcraft.domain.model

data class PromptTemplate(
    val id: String,
    val title: String,
    val category: PromptCategory,
    val systemPrompt: String,
    val userPromptTemplate: String,
    val variables: List<String>,
    val exampleOutput: String,
    val skill: String
)

enum class PromptCategory {
    ARCHITECTURE,
    UI_DESIGN,
    BUSINESS_LOGIC,
    TESTING,
    DEBUGGING,
    REFACTORING,
    DOCUMENTATION
}