package com.example.sicedroidmultiplatform

// Importaciones de Compose para la UI
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.sicedroidmultiplatform.database.DataCacheFactory
import com.example.sicedroidmultiplatform.ui.CargaAcademicaScreen
import com.example.sicedroidmultiplatform.ui.CalifFinalScreen
import com.example.sicedroidmultiplatform.ui.CalifUnidadesScreen
import com.example.sicedroidmultiplatform.ui.KardexScreen
import com.example.sicedroidmultiplatform.ui.LoginScreen
import com.example.sicedroidmultiplatform.ui.ProfileScreen

/**
 * Función principal de la aplicación en Compose Multiplatform.
 * Aquí se gestiona la navegación básica basada en el estado del ViewModel.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(cacheFactory: DataCacheFactory) {
    // Inicialización del ViewModel que manejará los datos y estados
    val snViewModel: SicenetViewModel = viewModel { SicenetViewModel(cacheFactory) }

    MaterialTheme {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("SICENET Multiplataforma") })
            }
        ) { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                color = MaterialTheme.colorScheme.background
            ) {
                // Estructura de navegación basada en el estado de uiState
                when (val state = snViewModel.uiState) {
                    // Pantalla de Login (se muestra si no hay sesión, está cargando o hubo error)
                    is SicenetUiState.NotLoggedIn,
                    is SicenetUiState.Loading,
                    is SicenetUiState.Error -> {
                        LoginScreen(
                            uiState = snViewModel.uiState,
                            onLoginClick = { matricula, password ->
                                snViewModel.login(matricula, password)
                            }
                        )
                    }

                    // Pantalla de Perfil del Alumno
                    is SicenetUiState.ProfileSuccess -> {
                        ProfileScreen(
                            profile = state.profile,
                            onLogoutClick = { snViewModel.logout() },
                            onCargaAcademicaClick = { snViewModel.getCargaAcademica() },
                            onKardexClick = { snViewModel.getKardex() },
                            onCalifUnidadesClick = { snViewModel.getCalifUnidades() },
                            onCalifFinalClick = { snViewModel.getCalifFinal() }
                        )
                    }

                    // Pantalla de Carga Académica
                    is SicenetUiState.CargaAcademicaSuccess -> {
                        CargaAcademicaScreen(
                            carga = state.carga,
                            onBackClick = { snViewModel.backToProfile() }
                        )
                    }

                    // Pantalla de Kardex
                    is SicenetUiState.KardexSuccess -> {
                        KardexScreen(
                            kardex = state.kardex,
                            onBackClick = { snViewModel.backToProfile() }
                        )
                    }

                    // Pantalla de Calificaciones por Unidad
                    is SicenetUiState.CalifUnidadesSuccess -> {
                        CalifUnidadesScreen(
                            calificaciones = state.calificaciones,
                            onBackClick = { snViewModel.backToProfile() }
                        )
                    }

                    // Pantalla de Calificaciones Finales
                    is SicenetUiState.CalifFinalSuccess -> {
                        CalifFinalScreen(
                            calificaciones = state.calificaciones,
                            onBackClick = { snViewModel.backToProfile() }
                        )
                    }
                }
            }
        }
    }
}
