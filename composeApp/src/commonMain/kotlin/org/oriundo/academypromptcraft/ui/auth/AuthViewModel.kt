package org.oriundo.academypromptcraft.ui.auth

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import org.oriundo.academypromptcraft.data.fake.FakeDataSource
import org.oriundo.academypromptcraft.domain.model.User

data class AuthState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val user: User? = null,
    val error: String? = null
)

class AuthViewModel : ViewModel() {

    var state by mutableStateOf(AuthState())
        private set

    fun login(email: String, password: String) {
        if (!validateEmail(email)) {
            state = state.copy(error = "Email inválido")
            return
        }
        if (password.length < 6) {
            state = state.copy(error = "La contraseña debe tener al menos 6 caracteres")
            return
        }

        state = state.copy(isLoading = true, error = null)

        // Simulate login with minimal delay
        state = state.copy(
            isLoading = false,
            isAuthenticated = true,
            user = FakeDataSource.currentUser
        )
    }

    fun register(name: String, email: String, password: String) {
        if (name.isBlank()) {
            state = state.copy(error = "El nombre es requerido")
            return
        }
        if (!validateEmail(email)) {
            state = state.copy(error = "Email inválido")
            return
        }
        if (password.length < 6) {
            state = state.copy(error = "La contraseña debe tener al menos 6 caracteres")
            return
        }

        state = state.copy(isLoading = true, error = null)

        // Simulate registration
        state = state.copy(
            isLoading = false,
            isAuthenticated = true,
            user = User(
                id = "user-new",
                name = name,
                email = email,
                createdAt = 1704067200000L
            )
        )
    }

    fun logout() {
        state = AuthState()
    }

    fun clearError() {
        state = state.copy(error = null)
    }

    private fun validateEmail(email: String): Boolean {
        return email.contains("@") && email.contains(".")
    }
}