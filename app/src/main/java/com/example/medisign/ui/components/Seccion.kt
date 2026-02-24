package com.example.medisign.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Encabezado visual de sección con título y separador horizontal.
 * Estandariza el espaciado y tipografía entre secciones del formulario.
 */
@Composable
fun Seccion(titulo: String) {
    Spacer(Modifier.height(20.dp))
    Text(
        text = titulo,
        style = MaterialTheme.typography.titleMedium
    )
    HorizontalDivider(Modifier.padding(vertical = 6.dp))
}
