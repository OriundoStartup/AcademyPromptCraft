package org.oriundo.academypromptcraft.ui.promptstudio

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.oriundo.academypromptcraft.data.fake.FakeDataSource
import org.oriundo.academypromptcraft.domain.model.PromptCategory
import org.oriundo.academypromptcraft.domain.model.PromptTemplate

data class PromptStudioState(
    val templates: List<PromptTemplate> = emptyList(),
    val selectedTemplate: PromptTemplate? = null,
    val variableValues: Map<String, String> = emptyMap(),
    val builtPrompt: String = "",
    val isLoading: Boolean = false,
    val error: String? = null,
    val searchQuery: String = "",
    val selectedCategory: PromptCategory? = null
)

class PromptStudioViewModel : ViewModel() {

    var state by mutableStateOf(PromptStudioState())
        private set

    init {
        loadTemplates()
    }

    private fun loadTemplates() {
        state = state.copy(isLoading = true)
        val templates = FakeDataSource.promptTemplates
        state = state.copy(
            templates = templates,
            isLoading = false
        )
    }

    fun selectTemplate(template: PromptTemplate) {
        state = state.copy(
            selectedTemplate = template,
            variableValues = emptyMap(),
            builtPrompt = ""
        )
    }

    fun updateVariable(key: String, value: String) {
        val newMap = state.variableValues.toMutableMap()
        newMap[key] = value
        state = state.copy(variableValues = newMap)
    }

    fun buildPrompt() {
        val template = state.selectedTemplate ?: return

        var userPrompt = template.userPromptTemplate

        state.variableValues.forEach { (key, value) ->
            userPrompt = userPrompt.replace("{{$key}}", value)
        }

        val fullPrompt = "${template.systemPrompt}\n\n$userPrompt"

        state = state.copy(builtPrompt = fullPrompt)
    }

    fun setSearchQuery(query: String) {
        state = state.copy(searchQuery = query)
        filterTemplates()
    }

    fun setSelectedCategory(category: PromptCategory?) {
        state = state.copy(selectedCategory = category)
        filterTemplates()
    }

    private fun filterTemplates() {
        val all = FakeDataSource.promptTemplates

        val filtered = all.filter { template ->
            val matchesSearch = state.searchQuery.isBlank() ||
                template.title.contains(state.searchQuery, ignoreCase = true) ||
                template.skill.contains(state.searchQuery, ignoreCase = true)

            val matchesCategory = state.selectedCategory == null ||
                template.category == state.selectedCategory

            matchesSearch && matchesCategory
        }

        state = state.copy(templates = filtered)
    }

    fun clearSelection() {
        state = state.copy(
            selectedTemplate = null,
            variableValues = emptyMap(),
            builtPrompt = ""
        )
    }
}