package com.example.medisign.ui.historiaclinica.secciones

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * Sección inferior del formulario: muestra el error (si hay) y el botón guardar.
 *
 * @param mensajeError  Mensaje de error a mostrar. Si es vacío, no se muestra nada.
 * @param isLoading     Controla el estado del botón (spinner vs texto).
 * @param onGuardar     Acción al presionar el botón.
 */
@Composable
fun SeccionBotonesYErrores(
    mensajeError: String,
    isLoading:    Boolean,
    onGuardar:    () -> Unit
) {
    // Tarjeta de error — solo visible si hay mensaje de error
    if (mensajeError.isNotBlank()) {
        Card(
            colors   = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.errorContainer
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier              = Modifier.padding(16.dp),
                verticalAlignment     = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text("❌", style = MaterialTheme.typography.headlineSmall)
                Text(
                    text  = mensajeError,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
        Spacer(Modifier.height(12.dp))
    }

    Button(
        onClick  = onGuardar,
        enabled  = !isLoading,
        modifier = Modifier.fillMaxWidth()
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                color    = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(Modifier.width(8.dp))
        }
        Text(if (isLoading) "Procesando..." else "Guardar y Enviar PDF")
    }
}
