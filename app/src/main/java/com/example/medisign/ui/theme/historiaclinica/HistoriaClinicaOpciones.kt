package com.example.medisign.ui.theme.historiaclinica

/**
 * Constantes de la pantalla de Historia Clínica.
 *
 * Centralizar las opciones de los dropdowns aquí tiene tres ventajas:
 *   1. No se recrean en cada recomposición del Composable.
 *   2. Son fácilmente localizables/traducibles en el futuro.
 *   3. Se pueden testear de forma aislada si se necesita validación.
 */
object HistoriaClinicaOpciones {

    val SEXO = listOf(
        "Femenino",
        "Masculino",
        "Otro",
        "Prefiero no decir"
    )

    val GRUPO_SANGUINEO = listOf(
        "A+", "A-",
        "B+", "B-",
        "AB+", "AB-",
        "O+", "O-"
    )

    val ESTADO_CIVIL = listOf(
        "Soltero/a",
        "Casado/a",
        "Unión libre",
        "Divorciado/a",
        "Viudo/a"
    )

    val TIPO_CONSULTA = listOf(
        "Visita física",
        "Videollamada"
    )

    val TABACO = listOf(
        "No",
        "Sí, ocasional",
        "Sí, diario",
        "Ex fumador/a"
    )

    val ALCOHOL = listOf(
        "No",
        "Ocasional",
        "Moderado",
        "Frecuente"
    )
}
