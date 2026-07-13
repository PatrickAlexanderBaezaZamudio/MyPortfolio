package com.example.sicedroidmultiplatform

// Importaciones necesarias para datos, red y procesamiento JSON
import com.example.sicedroidmultiplatform.data.*
import com.example.sicedroidmultiplatform.database.DataCache
import com.example.sicedroidmultiplatform.network.SicenetApiService
import io.ktor.client.*
import io.ktor.client.plugins.*
import io.ktor.client.plugins.cookies.*
import kotlinx.serialization.json.*

/**
 * SicenetRepository: Clase encargada de gestionar los datos de la aplicación.
 * Actúa como intermediario entre la red (API) y la memoria local (Cache).
 */
class SicenetRepository(private val cache: DataCache) {

    // Configuración de JSON para ignorar claves desconocidas y manejar valores nulos de forma segura
    private val json = Json {
        ignoreUnknownKeys = true
        coerceInputValues = true
    }

    // Cliente HTTP (Ktor) configurado con manejo de Cookies y Tiempos de espera (Timeouts)
    private val client = HttpClient {
        install(HttpCookies) {
            storage = AcceptAllCookiesStorage() // Guarda las cookies de sesión del servidor
        }
        install(HttpTimeout) {
            requestTimeoutMillis = 30_000
            connectTimeoutMillis = 15_000
        }
        expectSuccess = false
    }

    // Servicio que contiene las llamadas directas a la API SOAP del SICENET
    private val apiService = SicenetApiService(client)

    // ── Sección: Inicio de Sesión (Login) ────────────────────────────────────

    /**
     * Realiza el login del alumno. Extrae el JSON de la respuesta SOAP y lo convierte a objeto.
     */
    suspend fun login(matricula: String, password: String): AccesoLoginResult {
        val xml = apiService.login(matricula, password)
        val jsonStr = extractFromSoap(xml, "accesoLoginResult")
        return if (jsonStr.isNotEmpty() && jsonStr != "null") {
            runCatching { json.decodeFromString<AccesoLoginResult>(jsonStr) }.getOrDefault(AccesoLoginResult())
        } else AccesoLoginResult()
    }

    // ── Sección: Perfil del Alumno ───────────────────────────────────────────

    /**
     * Obtiene los datos generales del alumno (nombre, carrera, etc.) y los guarda en cache.
     */
    suspend fun getPerfilAcademico(): ProfileStudent {
        val xml = apiService.getPerfilAcademico()
        val jsonStr = extractFromSoap(xml, "getAlumnoAcademicoWithLineamientoResult")
        val profile = if (jsonStr.isNotEmpty() && jsonStr != "null") {
            runCatching { json.decodeFromString<ProfileStudent>(jsonStr) }.getOrDefault(ProfileStudent())
        } else ProfileStudent()
        if (profile.matricula.isNotEmpty()) cache.saveProfile(profile)
        return profile
    }

    /** Recupera el perfil guardado previamente en memoria */
    fun getCachedProfile(): ProfileStudent? = cache.getProfile()

    /** Recupera las calificaciones finales guardadas previamente en memoria */
    fun getCachedCalifFinal(): List<CalificacionFinal> = cache.getCalifFinal()

    // ── Sección: Carga Académica ──────────────────────────────────────────────

    /** Obtiene la lista de materias inscritas en el semestre actual */
    suspend fun getCargaAcademica(): List<CargaAcademica> {
        val xml = apiService.getCargaAcademica()
        val jsonStr = extractFromSoap(xml, "getCargaAcademicaByAlumnoResult")
        if (jsonStr.isEmpty() || jsonStr == "null") return emptyList()
        return runCatching {
            val array = toJsonArray(jsonStr, "lstCarga", "Carga", "carga")
            array.mapNotNull { element ->
                val obj = element.jsonObject
                // Mapeo manual de campos del JSON a nuestra clase de datos
                CargaAcademica(
                    clvOficial = obj.str("clvOficial", "ClvOficial", "ClvOfiMat", "clave"),
                    materia    = obj.str("Materia", "materia"),
                    grupo      = obj.str("Grupo", "grupo"),
                    creditos   = obj.int("C", "Creditos"),
                    docente    = obj.str("Docente", "docente"),
                    observaciones = obj.str("Observaciones", "obs"),
                    estadoMateria = obj.int("EstadoMateria", "estado"),
                    semestre   = obj.int("Semestre", "semActual")
                )
            }
        }.getOrDefault(emptyList()).also { list ->
            if (list.isNotEmpty()) cache.saveCargaAcademica(list)
        }
    }

    // ── Sección: Kardex (Historial Académico) ────────────────────────────────

    /** Obtiene todas las materias cursadas y sus calificaciones históricas */
    suspend fun getKardex(lineamiento: Int): List<KardexItem> {
        val xml = apiService.getKardexConPromedio(lineamiento)
        val jsonStr = extractFromSoap(xml, "getAllKardexConPromedioByAlumnoResult")
        if (jsonStr.isEmpty() || jsonStr == "null") return emptyList()
        return runCatching {
            val array = toJsonArray(jsonStr, "lstKardex")
            array.mapNotNull { element ->
                val obj = element.jsonObject
                val p1 = obj.str("P1", "Periodo")
                val a1 = obj.str("A1", "Anio")
                val periodo = listOf(p1, a1).filter { it.isNotBlank() }.joinToString(" ")
                KardexItem(
                    clvOficial   = obj.str("ClvOfiMat", "clvOficial"),
                    materia      = obj.str("Materia", "materia"),
                    semestre     = obj.int("S1", "Semestre"),
                    creditos     = obj.int("Cdts", "Creditos"),
                    calificacion = obj.str("Calif", "calif"),
                    acreditacion = obj.str("Acred", "acreditacion"),
                    periodo      = periodo.trim(),
                    observaciones = obj.str("Observaciones", "obs")
                )
            }
        }.getOrDefault(emptyList()).also { list ->
            if (list.isNotEmpty()) cache.saveKardex(list)
        }
    }

    // ── Sección: Calificaciones por Unidad ────────────────────────────────────

    /** Obtiene el desglose de calificaciones por cada unidad de las materias actuales */
    suspend fun getCalifUnidades(): List<CalificacionUnidad> {
        val xml = apiService.getCalifUnidades()
        val jsonStr = extractFromSoap(xml, "getCalifUnidadesByAlumnoResult")
        if (jsonStr.isEmpty() || jsonStr == "null") return emptyList()
        return runCatching {
            val array = toJsonArray(jsonStr, "lstCalif", "Calificaciones")
            array.flatMap { element ->
                val obj = element.jsonObject
                val clv     = obj.str("ClvMat", "clvOficial")
                val materia = obj.str("Materia", "materia").ifBlank { clv }
                // Itera sobre las posibles 10 unidades que puede tener una materia
                (1..10).mapNotNull { u ->
                    val calStr = obj.str("U$u", "C$u")
                    if (calStr.isNotBlank() && calStr != "null" && calStr != "--") {
                        val cal = calStr.toDoubleOrNull() ?: 0.0
                        if (cal > 0.0) CalificacionUnidad(
                            clvOficial    = clv,
                            materia       = materia,
                            unidad        = u,
                            calificacion  = cal,
                            fecha         = obj.str("Fecha$u", "Fecha"),
                            observaciones = obj.str("Observaciones", "obs")
                        ) else null
                    } else null
                }
            }
        }.getOrDefault(emptyList()).also { list ->
            if (list.isNotEmpty()) cache.saveCalifUnidades(list)
        }
    }

    /** Obtiene el promedio final de las materias del semestre actual */
    suspend fun getCalifFinal(modEducativo: Int): List<CalificacionFinal> {
        // 1. Obtenemos las materias de la carga académica actual para filtrar
        val cargaActual = getCargaAcademica()
        val clavesCarga = cargaActual.map { it.clvOficial.trim().uppercase() }.toSet()

        // 2. Realizamos la petición al nuevo endpoint
        val xml = apiService.getCalifFinal(modEducativo)
        val jsonStr = extractFromSoap(xml, "getAllCalifFinalByAlumnosResult")
        if (jsonStr.isEmpty() || jsonStr == "null") return emptyList()

        return runCatching {
            val array = toJsonArray(jsonStr, "lstFinal", "lstCargaCalif", "lstCalif", "Calificaciones")
            val result = array.mapNotNull { element ->
                val obj = element.jsonObject
                
                // Extraemos y normalizamos la clave para el filtrado
                val clvOriginal = obj.str("clvMat", "ClvMat", "ClvOfiMat", "clvOficial", "clave", "Clave")
                val clvNormalizada = clvOriginal.trim().uppercase()

                // SOLO procesamos si la materia pertenece a la carga académica actual
                if (clavesCarga.contains(clvNormalizada)) {
                    val calStr = obj.str("calif", "Calif", "calFinal", "califFinal", "calificacion", "Calificacion").ifBlank {
                        obj.double("calif", "Calif", "calFinal", "califFinal").takeIf { it != 0.0 }?.toString() ?: ""
                    }
                    val p1 = obj.str("P1", "P2", "periodo", "Periodo", "tipo")
                    val a1 = obj.str("A1", "A2", "anio", "Anio")
                    val periodo = listOf(p1, a1).filter { it.isNotBlank() }.joinToString(" ")
                    
                    CalificacionFinal(
                        clvOficial    = clvOriginal,
                        materia       = obj.str("materia", "Materia", "NomMat", "nombreMateria"),
                        grupo         = obj.str("grupo", "Grupo"),
                        calificacion  = calStr,
                        acreditacion  = obj.str("acreditado", "Acred", "acreditacion", "tipoAcred", "tipo_acred"),
                        periodo       = periodo.trim(),
                        creditos      = obj.int("C", "Cdts", "Creditos", "creditos", "cred"),
                        observaciones = obj.str("Observaciones", "observaciones", "obs")
                    )
                } else null
            }

            // Si el filtro por carga académica devolvió vacío pero el servidor sí trajo datos,
            // devolvemos todos los datos para evitar que la pantalla salga en blanco.
            if (result.isEmpty() && array.isNotEmpty()) {
                array.mapNotNull { element ->
                    val obj = element.jsonObject
                    val calStr = obj.str("calif", "Calif", "calFinal", "califFinal", "calificacion", "Calificacion").ifBlank {
                        obj.double("calif", "Calif", "calFinal", "califFinal").takeIf { it != 0.0 }?.toString() ?: ""
                    }
                    val p1 = obj.str("P1", "P2", "periodo", "Periodo", "tipo")
                    val a1 = obj.str("A1", "A2", "anio", "Anio")
                    val periodo = listOf(p1, a1).filter { it.isNotBlank() }.joinToString(" ")
                    
                    CalificacionFinal(
                        clvOficial    = obj.str("clvMat", "ClvMat", "ClvOfiMat", "clvOficial", "clave", "Clave"),
                        materia       = obj.str("materia", "Materia", "NomMat", "nombreMateria"),
                        grupo         = obj.str("grupo", "Grupo"),
                        calificacion  = calStr,
                        acreditacion  = obj.str("acreditado", "Acred", "acreditacion", "tipoAcred", "tipo_acred"),
                        periodo       = periodo.trim(),
                        creditos      = obj.int("C", "Cdts", "Creditos", "creditos", "cred"),
                        observaciones = obj.str("Observaciones", "observaciones", "obs")
                    )
                }
            } else result
        }.getOrDefault(emptyList()).also { list ->
            if (list.isNotEmpty()) cache.saveCalifFinal(list)
        }
    }

    // ── Sección: Gestión de Sesión ───────────────────────────────────────────

    /** Limpia los datos de la memoria cuando el usuario cierra sesión */
    fun clearSession() {
        cache.clearAll()
    }

    // ── Sección: Utilidades de Procesamiento (Helpers) ───────────────────────

    /** Extrae el contenido de una etiqueta específica dentro de una respuesta XML (SOAP) */
    private fun extractFromSoap(xml: String, tagName: String): String {
        val startTag = "<$tagName>"
        val endTag   = "</$tagName>"
        val s = xml.indexOf(startTag)
        val e = xml.indexOf(endTag)
        return if (s != -1 && e != -1) xml.substring(s + startTag.length, e) else ""
    }

    /** Convierte una cadena JSON en un JsonArray, buscando dentro de objetos si es necesario */
    private fun toJsonArray(jsonStr: String, vararg arrayKeys: String): JsonArray {
        if (jsonStr.isBlank() || jsonStr == "null" || jsonStr == "[]") return JsonArray(emptyList())
        return try {
            when (val el = json.parseToJsonElement(jsonStr)) {
                is JsonArray  -> el
                is JsonObject -> arrayKeys.firstNotNullOfOrNull { key ->
                    (el[key] as? JsonArray)?.takeIf { it.isNotEmpty() }
                } ?: JsonArray(emptyList())
                else -> JsonArray(emptyList())
            }
        } catch (e: Exception) { JsonArray(emptyList()) }
    }

    /** Intenta obtener un String del JSON probando múltiples nombres de llaves (keys) */
    private fun JsonObject.str(vararg keys: String): String {
        for (key in keys) {
            val v = this[key] ?: continue
            val s = (v as? JsonPrimitive)?.content ?: continue
            if (s.isNotBlank() && s != "null") return s
        }
        return ""
    }

    /** Intenta obtener un Entero (Int) del JSON de forma segura */
    private fun JsonObject.int(vararg keys: String): Int {
        for (key in keys) {
            val v = (this[key] as? JsonPrimitive) ?: continue
            v.intOrNull?.let { return it }
            v.content.toIntOrNull()?.let { return it }
        }
        return 0
    }

    /** Intenta obtener un Double del JSON de forma segura */
    private fun JsonObject.double(vararg keys: String): Double {
        for (key in keys) {
            val v = (this[key] as? JsonPrimitive) ?: continue
            v.doubleOrNull?.let { return it }
            v.content.toDoubleOrNull()?.let { return it }
        }
        return 0.0
    }
}
