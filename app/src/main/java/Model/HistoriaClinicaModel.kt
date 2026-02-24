
package com.example.medisign
import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName

@Serializable
data class HistoriaClinica(
    val fecha: String = "",
    val expediente: String = "",
    @SerialName("tipo_consulta")
    val tipoConsulta: String = "",
    val nombre: String = "",
    val sexo: String = "",
    val edad: Int? = null,
    @SerialName("grupo_sanguineo")
    val grupoSanguineo: String = "",
    val telefono: String = "",
    val celular: String = "",
    val email: String = "",
    @SerialName("fecha_nacimiento")
    val fechaNacimiento: String = "",
    @SerialName("estado_civil")
    val estadoCivil: String = "",
    val ocupacion: String = "",
    val direccion: String = "",
    val ciudad: String = "",
    val pais: String = "",
    @SerialName("referido_por")
    val referidoPor: String = "",
    @SerialName("actividad_fisica")
    val actividadFisica: String = "",
    val tabaco: String = "",
    val alcohol: String = "",
    @SerialName("otras_sustancias")
    val otrasSustancias: String = "",
    val embarazos: Int? = null,
    val partos: Int? = null,
    val cesareas: Int? = null,
    val abortos: Int? = null,
    @SerialName("ultima_menstruacion")
    val ultimaMenstruacion: String = "",
    val anticonceptivos: String = "",
    val peso: Double? = null,
    val estatura: Double? = null,
    val imc: Double? = null,
    val alergias: String = "",
    @SerialName("cirugias_previas")
    val cirugiasPrevias: String = "",
    val observaciones: String = ""
)
