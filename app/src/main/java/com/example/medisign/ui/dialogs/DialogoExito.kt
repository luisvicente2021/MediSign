package com.example.medisign.ui.dialogs

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Diálogo modal de confirmación de envío exitoso.
 *
 * Se mantiene visible hasta que el usuario presione "Aceptar".
 * El formulario NO se limpia hasta que [onCerrar] sea invocado,
 * garantizando que el usuario siempre vea la confirmación.
 *
 * @param expediente Número de expediente guardado, se muestra en el diálogo.
 * @param onCerrar   Callback ejecutado al aceptar. Aquí se debe limpiar el
 *                   formulario e inicializar el siguiente folio.
 */
@Composable
fun DialogoExito(
    expediente: String,
    onCerrar: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCerrar,
        icon = {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = "Operación exitosa",
                tint = Color(0xFF2E7D32),
                modifier = Modifier.size(56.dp)
            )
        },
        title = {
            Text(
                text = "¡Enviado correctamente!",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp
            )
        },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "La historia clínica fue guardada y el PDF se envió al correo del paciente.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(12.dp))
                Text(
                    text = "Expediente: $expediente",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        },
        confirmButton = {
            Button(
                onClick = onCerrar,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2E7D32)
                )
            ) {
                Text("Aceptar", color = Color.White)
            }
        }
    )
}
