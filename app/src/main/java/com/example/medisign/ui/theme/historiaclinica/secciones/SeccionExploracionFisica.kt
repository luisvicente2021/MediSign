package com.example.medisign.ui.historiaclinica.secciones

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.medisign.FormState
import com.example.medisign.ui.components.Campo
import com.example.medisign.ui.components.Seccion

@Composable
fun SeccionExploracionFisica(
    state:         FormState,
    imcCalculado:  Double?,
    onUpdate:      (FormState.() -> FormState) -> Unit
) {
    Seccion("Exploración Física")

    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment     = Alignment.CenterVertically
    ) {
        Campo(state.peso,     { onUpdate { copy(peso     = it) } }, "Peso (kg)",    Modifier.weight(1f))
        Campo(state.estatura, { onUpdate { copy(estatura = it) } }, "Estatura (m)", Modifier.weight(1f))
        OutlinedTextField(
            value         = imcCalculado?.let { "%.1f".format(it) } ?: "—",
            onValueChange = {},
            readOnly      = true,
            enabled       = false,
            label         = { Text("IMC") },
            modifier      = Modifier.weight(1f)
        )
    }

    imcCalculado?.let { imc ->
        val (clasificacion, color) = when {
            imc < 18.5 -> "Bajo peso" to MaterialTheme.colorScheme.tertiary
            imc < 25.0 -> "Normal ✓"  to MaterialTheme.colorScheme.primary
            imc < 30.0 -> "Sobrepeso" to MaterialTheme.colorScheme.secondary
            else       -> "Obesidad"  to MaterialTheme.colorScheme.error
        }
        Text(
            text     = "Clasificación: $clasificacion",
            color    = color,
            style    = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 4.dp)
        )
    }

    Spacer(Modifier.height(12.dp))
    Campo(state.alergias,        { onUpdate { copy(alergias        = it) } }, "Alergias")
    Spacer(Modifier.height(12.dp))
    Campo(state.cirugiasPrevias, { onUpdate { copy(cirugiasPrevias = it) } }, "Cirugías previas")
    Spacer(Modifier.height(12.dp))
    OutlinedTextField(
        value         = state.observaciones,
        onValueChange = { onUpdate { copy(observaciones = it) } },
        label         = { Text("Observaciones") },
        modifier      = Modifier
            .fillMaxWidth()
            .height(120.dp),
        maxLines = 5
    )
}
