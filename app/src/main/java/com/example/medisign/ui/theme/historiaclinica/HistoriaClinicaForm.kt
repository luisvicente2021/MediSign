package com.example.medisign.ui.historiaclinica

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.medisign.HistoriaClinica
import com.example.medisign.HistoriaClinicaViewModel
import com.example.medisign.ui.dialogs.DialogoExito
import com.example.medisign.ui.historiaclinica.secciones.*
import java.time.LocalDate
import java.time.Period
import java.time.format.DateTimeFormatter

/**
 * Orquestador principal del formulario de Historia Clínica.
 *
 * Este archivo SOLO debe:
 *   1. Leer el estado del ViewModel.
 *   2. Calcular valores derivados (edad, IMC).
 *   3. Componer las secciones en orden.
 *   4. Manejar el diálogo de éxito.
 *
 * Cada sección vive en su propio archivo dentro de /secciones/.
 */
@Composable
fun HistoriaClinicaForm(
    modifier:  Modifier = Modifier,
    viewModel: HistoriaClinicaViewModel = viewModel()
) {
    val context = LocalContext.current
    val state   by viewModel.formState.collectAsState()
    fun upd(block: com.example.medisign.FormState.() -> com.example.medisign.FormState) =
        viewModel.update(block)

    // Estado local de UI: el diálogo no pertenece al ViewModel
    var mostrarDialogoExito by remember { mutableStateOf(false) }
    var expedienteGuardado  by remember { mutableStateOf("") }

    // Inicializar fecha de hoy y folio consecutivo al entrar a la pantalla
    LaunchedEffect(Unit) { viewModel.inicializar(context) }

    // Valores derivados: se recalculan solo cuando sus inputs cambian
    val edadCalculada: Int? = remember(state.fechaNacimiento) {
        runCatching {
            Period.between(
                LocalDate.parse(state.fechaNacimiento, DateTimeFormatter.ofPattern("yyyy-MM-dd")),
                LocalDate.now()
            ).years
        }.getOrNull()
    }

    val imcCalculado: Double? = remember(state.peso, state.estatura) {
        val p = state.peso.toDoubleOrNull()
        val e = state.estatura.toDoubleOrNull()
        if (p != null && e != null && e > 0) p / (e * e) else null
    }

    // Diálogo de éxito: permanece hasta que el usuario presiona Aceptar
    if (mostrarDialogoExito) {
        DialogoExito(
            expediente = expedienteGuardado,
            onCerrar   = {
                mostrarDialogoExito = false
                viewModel.limpiarFormulario()
                viewModel.inicializar(context)
            }
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text("Historia Clínica", style = androidx.compose.material3.MaterialTheme.typography.headlineMedium)

        SeccionDatosGenerales(state = state, onUpdate = ::upd)
        SeccionInfoPersonal(state = state, edadCalculada = edadCalculada, onUpdate = ::upd)
        SeccionHabitos(state = state, onUpdate = ::upd)
        SeccionObstetrico(state = state, onUpdate = ::upd)
        SeccionExploracionFisica(state = state, imcCalculado = imcCalculado, onUpdate = ::upd)

        Spacer(Modifier.height(24.dp))

        SeccionBotonesYErrores(
            mensajeError = state.mensajeEstado.removePrefix("❌ ").takeIf {
                state.mensajeEstado.startsWith("❌")
            } ?: "",
            isLoading = state.isLoading,
            onGuardar = {
                if (state.nombre.isBlank() || state.email.isBlank()) {
                    viewModel.update { copy(mensajeEstado = "❌ Nombre y email son obligatorios") }
                    return@SeccionBotonesYErrores
                }
                val expedienteActual = state.expediente
                viewModel.guardarYEnviarPDF(
                    context      = context,
                    historia     = state.toHistoriaClinica(edadCalculada, imcCalculado),
                    emailDestino = state.email,
                    onSuccess    = {
                        viewModel.incrementarFolio(context)
                        expedienteGuardado  = expedienteActual
                        mostrarDialogoExito = true
                    },
                    onError = { error ->
                        viewModel.update { copy(mensajeEstado = "❌ $error") }
                    }
                )
            }
        )

        Spacer(Modifier.height(32.dp))
    }
}

/**
 * Extension function que convierte FormState → HistoriaClinica.
 * Al vivir aquí como extensión evitamos que el Composable conozca
 * los detalles de construcción del modelo de datos.
 */
private fun com.example.medisign.FormState.toHistoriaClinica(
    edadCalculada: Int?,
    imcCalculado:  Double?
) = HistoriaClinica(
    fecha              = fecha.ifEmpty { LocalDate.now().toString() },
    expediente         = expediente.ifEmpty { "EXP-${System.currentTimeMillis()}" },
    tipoConsulta       = tipoConsulta.ifEmpty { "Visita física" },
    nombre             = nombre,
    sexo               = sexo,
    edad               = edadCalculada ?: 0,
    grupoSanguineo     = grupoSanguineo,
    telefono           = telefono,
    celular            = celular,
    email              = email,
    fechaNacimiento    = fechaNacimiento,
    estadoCivil        = estadoCivil,
    ocupacion          = ocupacion,
    direccion          = direccion,
    ciudad             = ciudad,
    pais               = pais,
    referidoPor        = referidoPor,
    actividadFisica    = actividadFisica,
    tabaco             = tabaco,
    alcohol            = alcohol,
    otrasSustancias    = otrasSustancias,
    embarazos          = embarazos.toIntOrNull() ?: 0,
    partos             = partos.toIntOrNull() ?: 0,
    cesareas           = cesareas.toIntOrNull() ?: 0,
    abortos            = abortos.toIntOrNull() ?: 0,
    ultimaMenstruacion = ultimaMenstruacion,
    anticonceptivos    = anticonceptivos,
    peso               = peso.toDoubleOrNull() ?: 0.0,
    estatura           = estatura.toDoubleOrNull() ?: 0.0,
    imc                = imcCalculado ?: 0.0,
    alergias           = alergias,
    cirugiasPrevias    = cirugiasPrevias,
    observaciones      = observaciones
)
