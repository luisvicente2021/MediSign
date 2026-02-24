package com.example.medisign.ui.historiaclinica.secciones

import androidx.compose.foundation.layout.*
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.medisign.FormState
import com.example.medisign.ui.components.Campo
import com.example.medisign.ui.components.CampoDropdown
import com.example.medisign.ui.components.CampoFecha
import com.example.medisign.ui.components.Seccion
import com.example.medisign.ui.theme.historiaclinica.HistoriaClinicaOpciones

@Composable
fun SeccionInfoPersonal(
    state:         FormState,
    edadCalculada: Int?,
    onUpdate:      (FormState.() -> FormState) -> Unit
) {
    Seccion("Información Personal")
    Campo(state.nombre, { onUpdate { copy(nombre = it) } }, "Nombre completo")
    Spacer(Modifier.height(12.dp))

    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CampoDropdown(
            valor    = state.sexo,
            onCambio = { onUpdate { copy(sexo = it) } },
            etiqueta = "Sexo",
            opciones = HistoriaClinicaOpciones.SEXO,
            modifier = Modifier.weight(1f)
        )
        CampoDropdown(
            valor    = state.grupoSanguineo,
            onCambio = { onUpdate { copy(grupoSanguineo = it) } },
            etiqueta = "Grupo sanguíneo",
            opciones = HistoriaClinicaOpciones.GRUPO_SANGUINEO,
            modifier = Modifier.weight(1f)
        )
    }
    Spacer(Modifier.height(12.dp))

    Row(
        modifier              = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment     = Alignment.CenterVertically
    ) {
        CampoFecha(
            valor    = state.fechaNacimiento,
            onCambio = { onUpdate { copy(fechaNacimiento = it) } },
            etiqueta = "Fecha de nacimiento",
            modifier = Modifier.weight(2f)
        )
        OutlinedTextField(
            value         = edadCalculada?.let { "$it años" } ?: "—",
            onValueChange = {},
            readOnly      = true,
            enabled       = false,
            label         = { Text("Edad") },
            modifier      = Modifier.weight(1f)
        )
    }
    Spacer(Modifier.height(12.dp))

    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Campo(state.telefono, { onUpdate { copy(telefono = it) } }, "Teléfono", Modifier.weight(1f))
        Campo(state.celular,  { onUpdate { copy(celular  = it) } }, "Celular",  Modifier.weight(1f))
    }
    Spacer(Modifier.height(12.dp))
    Campo(state.email, { onUpdate { copy(email = it) } }, "Email")
    Spacer(Modifier.height(12.dp))

    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        CampoDropdown(
            valor    = state.estadoCivil,
            onCambio = { onUpdate { copy(estadoCivil = it) } },
            etiqueta = "Estado civil",
            opciones = HistoriaClinicaOpciones.ESTADO_CIVIL,
            modifier = Modifier.weight(1f)
        )
        Campo(state.ocupacion, { onUpdate { copy(ocupacion = it) } }, "Ocupación", Modifier.weight(1f))
    }
    Spacer(Modifier.height(12.dp))

    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        Campo(state.direccion, { onUpdate { copy(direccion = it) } }, "Dirección", Modifier.weight(2f))
        Campo(state.ciudad,    { onUpdate { copy(ciudad    = it) } }, "Ciudad",    Modifier.weight(1f))
        Campo(state.pais,      { onUpdate { copy(pais      = it) } }, "País",      Modifier.weight(1f))
    }
    Spacer(Modifier.height(12.dp))
    Campo(state.referidoPor, { onUpdate { copy(referidoPor = it) } }, "Referido por")
}
