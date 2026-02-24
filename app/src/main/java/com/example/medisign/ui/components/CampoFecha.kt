package com.example.medisign.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Campo de fecha con DatePicker integrado.
 * Formato de fecha esperado y emitido: "yyyy-MM-dd".
 *
 * Nota: el [rememberDatePickerState] se inicializa con la fecha actual
 * si [valor] está vacío o no es parseable.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CampoFecha(
    valor: String,
    onCambio: (String) -> Unit,
    etiqueta: String,
    modifier: Modifier = Modifier
) {
    var mostrarDialog by remember { mutableStateOf(false) }

    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")

    // Convierte la fecha string a milisegundos para el DatePicker
    val initialMillis = remember(valor) {
        if (valor.isNotEmpty()) {
            try {
                LocalDate.parse(valor, formatter).toEpochDay() * 86_400_000L
            } catch (_: Exception) {
                System.currentTimeMillis()
            }
        } else {
            System.currentTimeMillis()
        }
    }

    val datePickerState = rememberDatePickerState(
        initialSelectedDateMillis = initialMillis
    )

    OutlinedTextField(
        value = valor,
        onValueChange = {},
        readOnly = true,
        label = { Text(etiqueta) },
        trailingIcon = {
            IconButton(onClick = { mostrarDialog = true }) {
                Icon(Icons.Default.DateRange, contentDescription = "Seleccionar fecha")
            }
        },
        modifier = modifier.fillMaxWidth()
    )

    if (mostrarDialog) {
        DatePickerDialog(
            onDismissRequest = { mostrarDialog = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val fechaSeleccionada = LocalDate
                                .ofEpochDay(millis / 86_400_000L)
                                .format(formatter)
                            onCambio(fechaSeleccionada)
                        }
                        mostrarDialog = false
                    }
                ) { Text("Aceptar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialog = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }
}
