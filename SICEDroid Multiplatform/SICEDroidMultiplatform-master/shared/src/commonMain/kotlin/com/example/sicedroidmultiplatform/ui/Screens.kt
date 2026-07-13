package com.example.sicedroidmultiplatform.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sicedroidmultiplatform.data.*

/**
 * Este aarchivo contiene varias pantallas simples de listas de datos.
 * Se utiliza LazyColumn para mostrar elementos de manera eficiente.
 */

/** Pantalla que muestra la lista de materias inscritas */
@Composable
fun CargaAcademicaScreen(carga: List<CargaAcademica>, onBackClick: () -> Unit) {
    Scaffold(
        topBar = { 
            Button(onClick = onBackClick, modifier = Modifier.padding(8.dp)) { 
                Text("Regresar al Perfil") 
            } 
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            items(carga) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(item.materia, style = MaterialTheme.typography.titleMedium)
                        Text("Grupo: ${item.grupo} | Créditos: ${item.creditos}")
                        Text("Docente: ${item.docente}", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

/** Pantalla que muestra el historial académico (Kardex) */
@Composable
fun KardexScreen(kardex: List<KardexItem>, onBackClick: () -> Unit) {
    Scaffold(
        topBar = { 
            Button(onClick = onBackClick, modifier = Modifier.padding(8.dp)) { 
                Text("Regresar al Perfil") 
            } 
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            items(kardex) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    ListItem(
                        headlineContent = { Text(item.materia) },
                        supportingContent = { Text("Semestre: ${item.semestre} | Periodo: ${item.periodo}") },
                        trailingContent = { Text(item.calificacion, style = MaterialTheme.typography.headlineSmall) }
                    )
                }
            }
        }
    }
}

/** Pantalla que muestra las calificaciones detalladas por unidad */
@Composable
fun CalifUnidadesScreen(calificaciones: List<CalificacionUnidad>, onBackClick: () -> Unit) {
    Scaffold(
        topBar = { 
            Button(onClick = onBackClick, modifier = Modifier.padding(8.dp)) { 
                Text("Regresar al Perfil") 
            } 
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
            items(calificaciones) { item ->
                Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                    ListItem(
                        headlineContent = { Text("${item.materia} (Unidad ${item.unidad})") },
                        supportingContent = { Text("Fecha: ${item.fecha}") },
                        trailingContent = { Text("${item.calificacion}") }
                    )
                }
            }
        }
    }
}

/** Pantalla que muestra las calificaciones finales por materia */
@Composable
fun CalifFinalScreen(calificaciones: List<CalificacionFinal>, onBackClick: () -> Unit) {
    Scaffold(
        topBar = {
            Button(onClick = onBackClick, modifier = Modifier.padding(8.dp)) {
                Text("Regresar al Perfil")
            }
        }
    ) { padding ->
        if (calificaciones.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No hay calificaciones finales disponibles.")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(padding).padding(16.dp)) {
                items(calificaciones) { item ->
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(item.materia, style = MaterialTheme.typography.titleMedium)
                            if (item.grupo.isNotBlank()) {
                                Text("Grupo: ${item.grupo}", style = MaterialTheme.typography.bodySmall)
                            }
                            Text("Calificación: ${item.calificacion} | Acreditación: ${item.acreditacion}")
                            Text("Periodo: ${item.periodo} | Créditos: ${item.creditos}", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
