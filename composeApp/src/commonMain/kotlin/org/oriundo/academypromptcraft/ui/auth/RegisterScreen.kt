package org.oriundo.academypromptcraft.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.oriundo.academypromptcraft.ui.theme.AppColors

@Composable
fun RegisterScreen(
    state: AuthState,
    onRegister: (name: String, email: String, password: String) -> Unit,
    onNavigateToLogin: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var confirmError by remember { mutableStateOf<String?>(null) }

    fun validateAll(): Boolean {
        nameError = if (name.length < 2) "Mínimo 2 caracteres" else null
        emailError = if (!email.contains("@")) "Email inválido" else null
        passwordError = if (password.length < 8 || !password.any { it.isDigit() }) 
            "Mínimo 8 caracteres y un número" else null
        confirmError = if (password != confirmPassword) "Las contraseñas no coinciden" else null
        
        return nameError == null && emailError == null && passwordError == null && confirmError == null
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            modifier = Modifier
                .width(420.dp)
                .background(AppColors.SurfaceCard, RoundedCornerShape(16.dp))
                .padding(40.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            // Logo
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(modifier = Modifier.size(8.dp).background(AppColors.PrimaryPurple, RoundedCornerShape(4.dp)))
                Text("PromptCraft", color = AppColors.PrimaryViolet, fontWeight = FontWeight.SemiBold, fontSize = 18.sp)
            }

            // Title
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("Crea tu cuenta", color = AppColors.TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.SemiBold)
                Text("Comienza tu camino con IA", color = AppColors.TextSecondary, fontSize = 14.sp)
            }

            // Name
            OutlinedTextField(
                value = name, onValueChange = { name = it },
                label = { Text("Nombre completo") }, modifier = Modifier.fillMaxWidth(),
                singleLine = true, isError = nameError != null,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppColors.PrimaryPurple, unfocusedBorderColor = AppColors.BorderCard),
                shape = RoundedCornerShape(8.dp)
            )
            nameError?.let { Text(it, color = AppColors.PrimaryViolet, fontSize = 11.sp) }

            // Email
            OutlinedTextField(
                value = email, onValueChange = { email = it },
                label = { Text("Email") }, modifier = Modifier.fillMaxWidth(),
                singleLine = true, keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                isError = emailError != null,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppColors.PrimaryPurple, unfocusedBorderColor = AppColors.BorderCard),
                shape = RoundedCornerShape(8.dp)
            )
            emailError?.let { Text(it, color = AppColors.PrimaryViolet, fontSize = 11.sp) }

            // Password
            OutlinedTextField(
                value = password, onValueChange = { password = it },
                label = { Text("Contraseña") }, modifier = Modifier.fillMaxWidth(),
                singleLine = true, visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                isError = passwordError != null,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppColors.PrimaryPurple, unfocusedBorderColor = AppColors.BorderCard),
                shape = RoundedCornerShape(8.dp)
            )
            passwordError?.let { Text(it, color = AppColors.PrimaryViolet, fontSize = 11.sp) }

            // Confirm Password
            OutlinedTextField(
                value = confirmPassword, onValueChange = { confirmPassword = it },
                label = { Text("Confirmar contraseña") }, modifier = Modifier.fillMaxWidth(),
                singleLine = true, visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                isError = confirmError != null,
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = AppColors.PrimaryPurple, unfocusedBorderColor = AppColors.BorderCard),
                shape = RoundedCornerShape(8.dp)
            )
            confirmError?.let { Text(it, color = AppColors.PrimaryViolet, fontSize = 11.sp) }

            // Error from state
            state.error?.let { Text(it, color = AppColors.PrimaryViolet, fontSize = 12.sp, textAlign = TextAlign.Center, modifier = Modifier.fillMaxWidth()) }

            // Register Button
            Button(
                onClick = { if (validateAll()) onRegister(name, email, password) },
                modifier = Modifier.fillMaxWidth().height(48.dp),
                enabled = !state.isLoading,
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = AppColors.PrimaryPurple)
            ) {
                if (state.isLoading) CircularProgressIndicator(modifier = Modifier.size(20.dp), color = AppColors.TextPrimary, strokeWidth = 2.dp)
                else Text("Crear cuenta", color = AppColors.TextPrimary, fontSize = 15.sp, fontWeight = FontWeight.Medium)
            }

            // Login link
            Row {
                Text("¿Ya tienes cuenta?", color = AppColors.TextSecondary, fontSize = 14.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Inicia sesión", color = AppColors.PrimaryViolet, fontSize = 14.sp, fontWeight = FontWeight.Medium).let {
                    Text("Inicia sesión", color = AppColors.PrimaryViolet, fontSize = 14.sp, fontWeight = FontWeight.Medium, modifier = Modifier.clickable { onNavigateToLogin() })
                }
            }
        }
    }
}