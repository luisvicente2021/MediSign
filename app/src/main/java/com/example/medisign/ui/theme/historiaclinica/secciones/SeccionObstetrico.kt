package com.example.medisign.ui.historiaclinica.secciones

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.medisign.FormState
import com.example.medisign.ui.components.Campo
import com.example.medisign.ui.components.CampoFecha
import com.example.medisign.ui.components.Seccion

@Composable
fun SeccionObstetrico(
    state:    FormState,
    onUpdate: (FormState.() -> FormState) -> Unit
) {
    Seccion("Historial Obstétrico")
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Campo(state.embarazos, { onUpdate { copy(embarazos = it) } }, "Embarazos", Modifier.weight(1f))
        Campo(state.partos,    { onUpdate { copy(partos    = it) } }, "Partos",    Modifier.weight(1f))
        Campo(state.cesareas,  { onUpdate { copy(cesareas  = it) } }, "Cesáreas",  Modifier.weight(1f))
        Campo(state.abortos,   { onUpdate { copy(abortos   = it) } }, "Abortos",   Modifier.weight(1f))
    }
    Spacer(Modifier.height(12.dp))
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CampoFecha(
            valor    = state.ultimaMenstruacion,
            onCambio = { onUpdate { copy(ultimaMenstruacion = it) } },
            etiqueta = "Última menstruación",
            modifier = Modifier.weight(1f)
        )
        Campo(
            valor    = state.anticonceptivos,
            onCambio = { onUpdate { copy(anticonceptivos = it) } },
            etiqueta = "Anticonceptivos",
            modifier = Modifier.weight(1f)
        )
    }
}
