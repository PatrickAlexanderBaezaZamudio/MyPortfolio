package com.example.sicedroidmultiplatform

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.sicedroidmultiplatform.data.*
import com.example.sicedroidmultiplatform.database.DataCacheFactory
import kotlinx.coroutines.launch

/**
 * SicenetUiState: Define los diferentes estados posibles de la interfaz de usuario.
 * Esto ayuda a la UI a saber si debe mostrar un cargando, un error o los datos.
 */
sealed class SicenetUiState {
    object NotLoggedIn : SicenetUiState() // Estado inicial: No se ha iniciado sesión
    object Loading : SicenetUiState()     // Estado de carga (mientras se espera a la red)
    data class Error(val message: String) : SicenetUiState() // Para mostrar errores al usuario
    data class ProfileSuccess(val profile: ProfileStudent) : SicenetUiState() // Datos de perfil listos
    data class CargaAcademicaSuccess(val carga: List<CargaAcademica>) : SicenetUiState() // Carga lista
    data class KardexSuccess(val kardex: List<KardexItem>) : SicenetUiState() // Kardex listo
    data class CalifUnidadesSuccess(val calificaciones: List<CalificacionUnidad>) : SicenetUiState() // Unidades listas
    data class CalifFinalSuccess(val calificaciones: List<CalificacionFinal>) : SicenetUiState() // Finales listas
}

/**
 * SicenetViewModel: Maneja la lógica de negocio y mantiene el estado de la UI.
 * Sobrevive a cambios de configuración (como rotar la pantalla en Android).
 */
class SicenetViewModel(private val cacheFactory: DataCacheFactory) : ViewModel() {
    
    // El repositorio que gestiona las llamadas a red y cache
    private val repository = SicenetRepository(cacheFactory.createCache())

    // Estado actual de la UI, observable por Compose
    var uiState: SicenetUiState by mutableStateOf(SicenetUiState.NotLoggedIn)
        private set

    /** Lógica para iniciar sesión */
    fun login(matricula: String, password: String) {
        viewModelScope.launch {
            uiState = SicenetUiState.Loading
            val result = repository.login(matricula, password)
            if (result.acceso) {
                getProfile() // Si el login es exitoso, obtenemos el perfil automáticamente
            } else {
                uiState = SicenetUiState.Error("Error de acceso: ${result.estatus}")
            }
        }
    }

    /** Obtiene el perfil del alumno */
    private fun getProfile() {
        viewModelScope.launch {
            val profile = repository.getPerfilAcademico()
            uiState = SicenetUiState.ProfileSuccess(profile)
        }
    }

    /** Obtiene la carga académica (materias actuales) */
    fun getCargaAcademica() {
        viewModelScope.launch {
            uiState = SicenetUiState.Loading
            val carga = repository.getCargaAcademica()
            uiState = SicenetUiState.CargaAcademicaSuccess(carga)
        }
    }

    /** Obtiene el Kardex (historial de calificaciones) */
    fun getKardex() {
        viewModelScope.launch {
            uiState = SicenetUiState.Loading
            // Usamos un lineamiento por defecto (1) para este ejemplo
            val kardex = repository.getKardex(1)
            uiState = SicenetUiState.KardexSuccess(kardex)
        }
    }

    /** Obtiene las calificaciones por unidad */
    fun getCalifUnidades() {
        viewModelScope.launch {
            uiState = SicenetUiState.Loading
            val calif = repository.getCalifUnidades()
            uiState = SicenetUiState.CalifUnidadesSuccess(calif)
        }
    }

    /** Obtiene las calificaciones finales del repositorio */
    fun getCalifFinal() {
        val currentProfile = repository.getCachedProfile()
        val mod = currentProfile?.modEducativo ?: 0
        
        viewModelScope.launch {
            uiState = SicenetUiState.Loading
            val calif = repository.getCalifFinal(mod)
            uiState = SicenetUiState.CalifFinalSuccess(calif)
        }
    }

    /** Cierra la sesión y limpia los datos */
    fun logout() {
        repository.clearSession()
        uiState = SicenetUiState.NotLoggedIn
    }

    /** Vuelve a la pantalla de perfil desde cualquier otra sección */
    fun backToProfile() {
        val currentProfile = repository.getCachedProfile()
        if (currentProfile != null) {
            uiState = SicenetUiState.ProfileSuccess(currentProfile)
        } else {
            uiState = SicenetUiState.NotLoggedIn
        }
    }
}
