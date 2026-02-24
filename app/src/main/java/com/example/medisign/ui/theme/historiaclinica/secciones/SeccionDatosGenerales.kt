package com.example.medisign.ui.historiaclinica.secciones

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.medisign.FormState
import com.example.medisign.ui.components.Campo
import com.example.medisign.ui.components.CampoDropdown
import com.example.medisign.ui.components.Seccion
import com.example.medisign.ui.components.CampoFecha
import com.example.medisign.ui.theme.historiaclinica.HistoriaClinicaOpciones


@Composable
fun SeccionDatosGenerales(
    state: FormState,
    onUpdate: (FormState.() -> FormState) -> Unit
) {
    Seccion("Datos Generales")
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CampoFecha(
            valor    = state.fecha,
            onCambio = { onUpdate { copy(fecha = it) } },
            etiqueta = "Fecha de consulta",
            modifier = Modifier.weight(1f)
        )
        Campo(
            valor    = state.expediente,
            onCambio = { onUpdate { copy(expediente = it) } },
            etiqueta = "No. expediente",
            modifier = Modifier.weight(1f)
        )
    }
    Spacer(Modifier.height(12.dp))
    CampoDropdown(
        valor    = state.tipoConsulta,
        onCambio = { onUpdate { copy(tipoConsulta = it) } },
        etiqueta = "Tipo de consulta",
        opciones = HistoriaClinicaOpciones.TIPO_CONSULTA
    )
}
