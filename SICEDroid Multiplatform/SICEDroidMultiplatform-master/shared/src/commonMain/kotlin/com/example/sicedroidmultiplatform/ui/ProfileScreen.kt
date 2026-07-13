package com.example.sicedroidmultiplatform.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sicedroidmultiplatform.data.ProfileStudent

/**
 * ProfileScreen: Pantalla principal después de iniciar sesión.
 * Muestra el nombre del alumno y botones para navegar a otras secciones.
 */
@Composable
fun ProfileScreen(
    profile: ProfileStudent,
    onLogoutClick: () -> Unit,
    onCargaAcademicaClick: () -> Unit,
    onKardexClick: () -> Unit,
    onCalifUnidadesClick: () -> Unit,
    onCalifFinalClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.padding(16.dp)) {
        // Información básica del alumno
        Text("Bienvenido, ${profile.nombre}", style = MaterialTheme.typography.headlineSmall)
        Text("Matrícula: ${profile.matricula}")
        Text("Carrera: ${profile.carrera}")
        
        Spacer(modifier = Modifier.height(24.dp))
        
        // Menú de opciones
        Button(onClick = onCargaAcademicaClick, modifier = Modifier.fillMaxWidth()) {
            Text("Ver Carga Académica")
        }
        Spacer(modifier = Modifier.height(8.dp))
        
        Button(onClick = onKardexClick, modifier = Modifier.fillMaxWidth()) {
            Text("Consultar Kardex")
        }
        Spacer(modifier = Modifier.height(8.dp))
        
        Button(onClick = onCalifUnidadesClick, modifier = Modifier.fillMaxWidth()) {
            Text("Calificaciones por Unidad")
        }
        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = onCalifFinalClick, modifier = Modifier.fillMaxWidth()) {
            Text("Calificaciones Finales")
        }
        
        // Espacio flexible para empujar el botón de logout al final
        Spacer(modifier = Modifier.weight(1f))
        
        // Botón para cerrar sesión
        OutlinedButton(
            onClick = onLogoutClick, 
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error)
        ) {
            Text("Cerrar Sesión")
        }
    }
}
