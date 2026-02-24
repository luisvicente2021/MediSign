package com.example.medisign.ui.historiaclinica.secciones

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.medisign.FormState
import com.example.medisign.ui.components.Campo
import com.example.medisign.ui.components.CampoDropdown
import com.example.medisign.ui.components.Seccion
import com.example.medisign.ui.theme.historiaclinica.HistoriaClinicaOpciones

@Composable
fun SeccionHabitos(
    state:    FormState,
    onUpdate: (FormState.() -> FormState) -> Unit
) {
    Seccion("Hábitos")
    Campo(state.actividadFisica, { onUpdate { copy(actividadFisica = it) } }, "Actividad física")
    Spacer(Modifier.height(12.dp))

    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CampoDropdown(
            valor    = state.tabaco,
            onCambio = { onUpdate { copy(tabaco = it) } },
            etiqueta = "Tabaco",
            opciones = HistoriaClinicaOpciones.TABACO,
            modifier = Modifier.weight(1f)
        )
        CampoDropdown(
            valor    = state.alcohol,
            onCambio = { onUpdate { copy(alcohol = it) } },
            etiqueta = "Alcohol",
            opciones = HistoriaClinicaOpciones.ALCOHOL,
            modifier = Modifier.weight(1f)
        )
    }
    Spacer(Modifier.height(12.dp))
    Campo(state.otrasSustancias, { onUpdate { copy(otrasSustancias = it) } }, "Otras sustancias")
}
