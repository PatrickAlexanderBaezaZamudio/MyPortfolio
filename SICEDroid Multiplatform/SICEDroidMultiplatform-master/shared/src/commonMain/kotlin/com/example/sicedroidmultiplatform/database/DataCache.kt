package com.example.sicedroidmultiplatform.database

import com.example.sicedroidmultiplatform.data.*

/**
 * DataCache: Clase simple para almacenar datos en la memoria RAM del dispositivo.
 * Permite que la aplicación no tenga que volver a descargar datos si el usuario
 * navega entre pantallas durante la misma sesión.
 */
class DataCache {
    private var profile: ProfileStudent? = null
    private var cargaAcademica: List<CargaAcademica> = emptyList()
    private var kardex: List<KardexItem> = emptyList()
    private var califUnidades: List<CalificacionUnidad> = emptyList()
    private var califFinal: List<CalificacionFinal> = emptyList()

    // Métodos para guardar y recuperar el perfil
    fun saveProfile(profile: ProfileStudent) { this.profile = profile }
    fun getProfile(): ProfileStudent? = profile

    // Métodos para la carga académica
    fun saveCargaAcademica(list: List<CargaAcademica>) { this.cargaAcademica = list }
    fun getCargaAcademica(): List<CargaAcademica> = cargaAcademica

    // Métodos para el historial académico (Kardex)
    fun saveKardex(list: List<KardexItem>) { this.kardex = list }
    fun getKardex(): List<KardexItem> = kardex

    // Métodos para calificaciones por unidad
    fun saveCalifUnidades(list: List<CalificacionUnidad>) { this.califUnidades = list }
    fun getCalifUnidades(): List<CalificacionUnidad> = califUnidades

    // Métodos para calificaciones finales
    fun saveCalifFinal(list: List<CalificacionFinal>) { this.califFinal = list }
    fun getCalifFinal(): List<CalificacionFinal> = califFinal

    /** Limpia todos los datos (útil al cerrar sesión) */
    fun clearAll() {
        profile = null
        cargaAcademica = emptyList()
        kardex = emptyList()
        califUnidades = emptyList()
        califFinal = emptyList()
    }
}
