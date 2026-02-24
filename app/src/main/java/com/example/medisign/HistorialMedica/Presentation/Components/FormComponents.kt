

// FormComponents.kt
package com.example.medisign.HistorialMedica.Presentation.Components


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


// MARK: - Section Header
@Composable
fun SectionHeader(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            modifier = Modifier.size(32.dp),
            shape = RoundedCornerShape(8.dp),
            color = MedicalBlue
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.padding(6.dp),
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.width(10.dp))

        Text(
            text = title,
            style = TextStyle(
                fontSize = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextDark
            )
        )
    }
}

// MARK: - Input Field
@Composable
fun FormTextField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1,
    maxLines: Int = 1
) {
    Column(modifier = modifier) {
        Text(
            text = label.uppercase(),
            style = TextStyle(
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                color = TextGray,
                letterSpacing = 0.5.sp
            )
        )

        Spacer(modifier = Modifier.height(4.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    text = placeholder.ifEmpty { label },
                    style = TextStyle(fontSize = 13.sp, color = TextGray.copy(alpha = 0.5f))
                )
            },
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(fontSize = 13.sp, color = TextDark),
            singleLine = singleLine,
            minLines = minLines,
            maxLines = maxLines,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MedicalBlue,
                unfocusedBorderColor = BorderGray,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White
            ),
            shape = RoundedCornerShape(4.dp)
        )
    }
}

// MARK: - Toggle Row with Detail
@Composable
fun FormToggleRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    detailValue: String,
    onDetailChange: (String) -> Unit,
    detailLabel: String,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                style = TextStyle(fontSize = 13.sp, color = TextDark)
            )

            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange,
                colors = SwitchDefaults.colors(
                    checkedThumbColor = Color.White,
                    checkedTrackColor = MedicalBlue,
                    uncheckedThumbColor = Color.White,
                    uncheckedTrackColor = TextGray
                )
            )
        }

        if (checked) {
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = detailValue,
                onValueChange = onDetailChange,
                placeholder = {
                    Text(
                        text = detailLabel,
                        style = TextStyle(fontSize = 12.sp, color = TextGray.copy(alpha = 0.5f))
                    )
                },
                modifier = Modifier.fillMaxWidth(),
                textStyle = TextStyle(fontSize = 12.sp, color = TextDark),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MedicalBlue,
                    unfocusedBorderColor = BorderGray.copy(alpha = 0.5f),
                    focusedContainerColor = BackgroundGray,
                    unfocusedContainerColor = BackgroundGray
                ),
                shape = RoundedCornerShape(6.dp)
            )
        }
    }
}

// MARK: - Card Container
@Composable
fun CardContainer(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(14.dp),
                ambientColor = TextDark.copy(alpha = 0.06f)
            ),
        shape = RoundedCornerShape(14.dp),
        color = Color.White
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

// MARK: - Radio Button Row
@Composable
fun FormRadioButton(
    selected: Boolean,
    onClick: () -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .padding(horizontal = 12.dp, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick,
            colors = RadioButtonDefaults.colors(
                selectedColor = MedicalBlue,
                unselectedColor = TextGray
            )
        )

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = label,
            style = TextStyle(
                fontSize = 13.sp,
                fontWeight = if (selected) FontWeight.Medium else FontWeight.Normal,
                color = if (selected) MedicalBlue else TextGray
            )
        )
    }
}

// MARK: - Checkbox Group
@Composable
fun FormCheckbox(
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    label: String,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = CheckboxDefaults.colors(
                checkedColor = MedicalBlue,
                uncheckedColor = TextGray
            )
        )

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = label,
            style = TextStyle(fontSize = 13.sp, color = TextDark)
        )
    }
}

// MARK: - IMC Display
@Composable
fun IMCDisplay(
    imc: Double?,
    categoria: String,
    modifier: Modifier = Modifier
) {
    val imcColor = when {
        imc == null -> TextGray
        imc < 18.5 -> Color(0xFF3498DB)
        imc < 25.0 -> Color(0xFF2ECC71)
        imc < 30.0 -> Color(0xFFF39C12)
        else -> Color(0xFFE74C3C)
    }

    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        // IMC Value
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = imc?.let { String.format("%.1f", it) } ?: "-",
                style = TextStyle(
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = imcColor
                )
            )
            Text(
                text = "kg/m²",
                style = TextStyle(fontSize = 11.sp, color = TextGray)
            )
        }

        // Categoría
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = categoria,
                style = TextStyle(
                    fontSize = 15.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = imcColor
                )
            )
            Text(
                text = "Categoría",
                style = TextStyle(fontSize = 11.sp, color = TextGray)
            )
        }
    }
}