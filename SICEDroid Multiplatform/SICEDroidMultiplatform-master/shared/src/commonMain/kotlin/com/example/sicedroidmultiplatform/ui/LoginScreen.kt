package com.example.sicedroidmultiplatform.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.sicedroidmultiplatform.SicenetUiState

/**
 * LoginScreen: Pantalla de inicio de sesión.
 * Permite al usuario ingresar su matrícula y contraseña para acceder al sistema.
 */
@Composable
fun LoginScreen(
    uiState: SicenetUiState,
    onLoginClick: (matricula: String, password: String) -> Unit,
    modifier: Modifier = Modifier
) {
    // Variables de estado para guardar lo que el usuario escribe
    var matricula by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "SICENET",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Campo de texto para la matrícula
        OutlinedTextField(
            value = matricula,
            onValueChange = { matricula = it },
            label = { Text("Matrícula") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),
            modifier = Modifier.fillMaxWidth(),
            enabled = uiState !is SicenetUiState.Loading // Se deshabilita mientras carga
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Campo de texto para la contraseña (oculta caracteres)
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            modifier = Modifier.fillMaxWidth(),
            enabled = uiState !is SicenetUiState.Loading
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Muestra un mensaje de error si el estado es Error
        if (uiState is SicenetUiState.Error) {
            Text(
                text = uiState.message,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(modifier = Modifier.height(8.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Muestra un indicador de carga o el botón de acceso
        when (uiState) {
            is SicenetUiState.Loading -> {
                CircularProgressIndicator(modifier = Modifier.size(48.dp))
            }
            else -> {
                Button(
                    onClick = { onLoginClick(matricula, password) },
                    enabled = matricula.isNotBlank() && password.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Iniciar Sesión")
                }
            }
        }
    }
}
