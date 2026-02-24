package com.example.medisign

import android.content.Context
import android.util.Base64
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import io.github.jan.supabase.functions.functions
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlinx.serialization.json.putJsonObject
import java.time.LocalDate
import java.time.format.DateTimeFormatter

// ─────────────────────────────────────────────────────────────────────────────
// FormState
// ─────────────────────────────────────────────────────────────────────────────
data class FormState(
    val fecha: String = "",
    val expediente: String = "",
    val tipoConsulta: String = "",
    val nombre: String = "",
    val sexo: String = "",
    val fechaNacimiento: String = "",
    val grupoSanguineo: String = "",
    val telefono: String = "",
    val celular: String = "",
    val email: String = "",
    val estadoCivil: String = "",
    val ocupacion: String = "",
    val direccion: String = "",
    val ciudad: String = "",
    val pais: String = "",
    val referidoPor: String = "",
    val actividadFisica: String = "",
    val tabaco: String = "",
    val alcohol: String = "",
    val otrasSustancias: String = "",
    val embarazos: String = "",
    val partos: String = "",
    val cesareas: String = "",
    val abortos: String = "",
    val ultimaMenstruacion: String = "",
    val anticonceptivos: String = "",
    val peso: String = "",
    val estatura: String = "",
    val alergias: String = "",
    val cirugiasPrevias: String = "",
    val observaciones: String = "",
    val isLoading: Boolean = false,
    val mensajeEstado: String = ""
)

// ─────────────────────────────────────────────────────────────────────────────
// ViewModel
// ─────────────────────────────────────────────────────────────────────────────
class HistoriaClinicaViewModel : ViewModel() {

    private val supabase = SupabaseProvider.client

    private val _formState = MutableStateFlow(FormState())
    val formState: StateFlow<FormState> = _formState.asStateFlow()

    fun update(block: FormState.() -> FormState) = _formState.update { it.block() }

    /**
     * Inicializa el formulario con la fecha de hoy y el siguiente folio consecutivo.
     * Llamar desde LaunchedEffect(Unit) en el Composable.
     */
    fun inicializar(context: Context) {
        val prefs = context.getSharedPreferences("medisign_prefs", Context.MODE_PRIVATE)
        val folioSiguiente = prefs.getInt("ultimo_folio", 0) + 1
        val folioStr = "%04d".format(folioSiguiente)
        val fechaHoy = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"))
        _formState.update { it.copy(fecha = fechaHoy, expediente = folioStr) }
    }

    /**
     * Incrementa y persiste el folio en SharedPreferences.
     * Llamar solo tras un guardado exitoso.
     */
    fun incrementarFolio(context: Context) {
        val prefs = context.getSharedPreferences("medisign_prefs", Context.MODE_PRIVATE)
        val folioActual = prefs.getInt("ultimo_folio", 0) + 1
        prefs.edit().putInt("ultimo_folio", folioActual).apply()
    }

    /**
     * Limpia los campos del formulario conservando fecha y expediente
     * hasta que inicializar() los reasigne con los valores nuevos.
     */
    fun limpiarFormulario() = _formState.update {
        FormState(
            fecha      = it.fecha,
            expediente = it.expediente
        )
    }

    /**
     * Flujo completo automático:
     * 1. Guarda JSON en Supabase
     * 2. Genera PDF en el dispositivo (hilo IO)
     * 3. Convierte PDF a Base64
     * 4. Llama Edge Function → Resend envía el email con el PDF adjunto
     */
    fun guardarYEnviarPDF(
        context: Context,
        historia: HistoriaClinica,
        emailDestino: String,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        _formState.update { it.copy(isLoading = true, mensajeEstado = "") }

        viewModelScope.launch {
            try {
                // 1 ── Guardar en Supabase ────────────────────────────────────
                println("🔄 Guardando en Supabase...")
                supabase.postgrest["historia_clinica"].insert(historia)
                println("✅ Historia guardada")

                // 2 ── Generar PDF localmente ─────────────────────────────────
                println("🔄 Generando PDF...")
                val pdfFile = withContext(Dispatchers.IO) {
                    PdfGenerator.generarHistoriaClinica(context, historia)
                }
                println("✅ PDF generado: ${pdfFile.absolutePath}")

                // 3 ── Convertir a Base64 ─────────────────────────────────────
                val pdfBase64 = withContext(Dispatchers.IO) {
                    Base64.encodeToString(pdfFile.readBytes(), Base64.NO_WRAP)
                }
                println("✅ PDF convertido a Base64 (${pdfBase64.length} chars)")

                // 4 ── Llamar Edge Function ───────────────────────────────────
                println("🔄 Enviando email via Resend...")
                val payload = buildJsonObject {
                    putJsonObject("historia") {
                        put("nombre",     historia.nombre)
                        put("expediente", historia.expediente)
                        put("fecha",      historia.fecha)
                    }
                    put("emailDestino", emailDestino)
                    put("pdfBase64",    pdfBase64)
                }

                println("📤 Llamando Edge Function: generar-y-enviar-pdf")
                println("📤 emailDestino: $emailDestino")
                println("📤 payload size: ${payload.toString().length} chars")

                val result = supabase.functions.invoke(
                    function = "generar-y-enviar-pdf",
                    body = payload
                )

                println("✅ Edge Function respondió")
                println("✅ status: ${result.status}")
                println("✅ Email enviado a $emailDestino")

                // Limpiar PDF de caché
                withContext(Dispatchers.IO) { pdfFile.delete() }

                _formState.update { it.copy(isLoading = false) }
                onSuccess()

            } catch (e: Exception) {
                println("❌ ${e::class.simpleName}: ${e.message}")
                e.printStackTrace()
                _formState.update { it.copy(isLoading = false) }
                onError(e.message ?: "Error desconocido")
            }
        }
    }

    // ── Otras funciones ───────────────────────────────────────────────────────

    fun insertarHistoria(
        historia: HistoriaClinica,
        onSuccess: () -> Unit,
        onError: (String) -> Unit
    ) {
        viewModelScope.launch {
            try {
                supabase.postgrest["historia_clinica"].insert(historia)
                onSuccess()
            } catch (e: Exception) {
                onError(e.message ?: "Error desconocido")
            }
        }
    }

    suspend fun obtenerHistorias(): List<HistoriaClinica> {
        return try {
            supabase.postgrest["historia_clinica"]
                .select().decodeList<HistoriaClinica>()
        } catch (e: Exception) {
            println("Error: ${e.message}")
            emptyList()
        }
    }

    suspend fun obtenerHistoriaPorExpediente(expediente: String): HistoriaClinica? {
        return try {
            supabase.postgrest["historia_clinica"]
                .select { filter { eq("expediente", expediente) } }
                .decodeSingleOrNull<HistoriaClinica>()
        } catch (e: Exception) {
            println("Error: ${e.message}")
            null
        }
    }
}