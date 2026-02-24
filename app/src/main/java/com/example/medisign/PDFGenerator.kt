package com.example.medisign

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import java.io.File

object PdfGenerator {

    private const val PAGE_WIDTH  = 595   // A4 en puntos (72dpi)
    private const val PAGE_HEIGHT = 842
    private const val MARGIN      = 40f
    private const val LINE_HEIGHT = 18f

    fun generarHistoriaClinica(context: Context, historia: HistoriaClinica): File {

        val document = PdfDocument()
        var pageNumber = 1
        var pageInfo   = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
        var page       = document.startPage(pageInfo)
        var canvas     = page.canvas
        var y          = MARGIN

        // ── Estilos ─────────────────────────────────────────────────────────────
        val paintTitulo = Paint().apply {
            color     = Color.rgb(30, 90, 160)
            textSize  = 20f
            isFakeBoldText = true
        }
        val paintSeccion = Paint().apply {
            color     = Color.rgb(30, 90, 160)
            textSize  = 13f
            isFakeBoldText = true
        }
        val paintLabel = Paint().apply {
            color     = Color.DKGRAY
            textSize  = 10f
            isFakeBoldText = true
        }
        val paintValor = Paint().apply {
            color     = Color.BLACK
            textSize  = 10f
        }
        val paintLinea = Paint().apply {
            color     = Color.rgb(200, 210, 230)
            strokeWidth = 1f
        }

        // Función interna para saltar de página cuando sea necesario
        fun checkPage() {
            if (y > PAGE_HEIGHT - MARGIN - LINE_HEIGHT) {
                document.finishPage(page)
                pageNumber++
                pageInfo = PdfDocument.PageInfo.Builder(PAGE_WIDTH, PAGE_HEIGHT, pageNumber).create()
                page     = document.startPage(pageInfo)
                canvas   = page.canvas
                y        = MARGIN
            }
        }

        fun drawTitulo(texto: String) {
            checkPage()
            canvas.drawText(texto, MARGIN, y, paintTitulo)
            y += LINE_HEIGHT + 4f
            canvas.drawLine(MARGIN, y, PAGE_WIDTH - MARGIN, y, paintLinea)
            y += LINE_HEIGHT
        }

        fun drawSeccion(texto: String) {
            checkPage()
            y += 6f
            canvas.drawText(texto.uppercase(), MARGIN, y, paintSeccion)
            y += 4f
            canvas.drawLine(MARGIN, y, PAGE_WIDTH - MARGIN, y, paintLinea)
            y += LINE_HEIGHT
        }

        // Campo en dos columnas: "LABEL   valor"
        fun drawCampo(label: String, valor: String, xOffset: Float = MARGIN) {
            checkPage()
            canvas.drawText("$label:", xOffset, y, paintLabel)
            canvas.drawText(valor.ifEmpty { "—" }, xOffset + 130f, y, paintValor)
            y += LINE_HEIGHT
        }

        // Dos campos en la misma fila
        fun drawCampoDoble(
            label1: String, valor1: String,
            label2: String, valor2: String
        ) {
            checkPage()
            val mid = (PAGE_WIDTH / 2).toFloat()
            canvas.drawText("$label1:", MARGIN, y, paintLabel)
            canvas.drawText(valor1.ifEmpty { "—" }, MARGIN + 120f, y, paintValor)
            canvas.drawText("$label2:", mid, y, paintLabel)
            canvas.drawText(valor2.ifEmpty { "—" }, mid + 120f, y, paintValor)
            y += LINE_HEIGHT
        }

        fun drawTextoLargo(label: String, valor: String) {
            checkPage()
            canvas.drawText("$label:", MARGIN, y, paintLabel)
            y += LINE_HEIGHT - 4f
            // Partir en líneas de ~80 caracteres
            val texto = valor.ifEmpty { "—" }
            val chunkSize = 85
            texto.chunked(chunkSize).forEach { linea ->
                checkPage()
                canvas.drawText(linea, MARGIN + 10f, y, paintValor)
                y += LINE_HEIGHT - 2f
            }
            y += 4f
        }

        // ── Encabezado ───────────────────────────────────────────────────────────
        drawTitulo("Historia Clínica")

        drawCampoDoble("Fecha", historia.fecha, "Expediente", historia.expediente)
        drawCampo("Tipo de consulta", historia.tipoConsulta)

        // ── Información personal ─────────────────────────────────────────────────
        drawSeccion("Información Personal")
        drawCampo("Nombre", historia.nombre)
        drawCampoDoble("Sexo", historia.sexo, "Edad", "${historia.edad} años")
        drawCampoDoble("Fecha de nacimiento", historia.fechaNacimiento, "Grupo sanguíneo", historia.grupoSanguineo)
        drawCampoDoble("Teléfono", historia.telefono, "Celular", historia.celular)
        drawCampo("Email", historia.email)
        drawCampoDoble("Estado civil", historia.estadoCivil, "Ocupación", historia.ocupacion)
        drawCampo("Dirección", historia.direccion)
        drawCampoDoble("Ciudad", historia.ciudad, "País", historia.pais)
        drawCampo("Referido por", historia.referidoPor)

        // ── Hábitos ──────────────────────────────────────────────────────────────
        drawSeccion("Hábitos")
        drawCampo("Actividad física", historia.actividadFisica)
        drawCampoDoble("Tabaco", historia.tabaco, "Alcohol", historia.alcohol)
        drawCampo("Otras sustancias", historia.otrasSustancias)

        // ── Historial obstétrico ─────────────────────────────────────────────────
        drawSeccion("Historial Obstétrico")
        drawCampoDoble("Embarazos", "${historia.embarazos}", "Partos", "${historia.partos}")
        drawCampoDoble("Cesáreas", "${historia.cesareas}", "Abortos", "${historia.abortos}")
        drawCampoDoble("Última menstruación", historia.ultimaMenstruacion, "Anticonceptivos", historia.anticonceptivos)

        // ── Exploración física ───────────────────────────────────────────────────
        drawSeccion("Exploración Física")
        drawCampoDoble("Peso", "${historia.peso} kg", "Estatura", "${historia.estatura} m")
        val imcVal = historia.imc ?: 0.0
        drawCampo("IMC", "${"%.1f".format(imcVal)} — ${clasificarImc(imcVal)}")
        drawTextoLargo("Alergias", historia.alergias)
        drawTextoLargo("Cirugías previas", historia.cirugiasPrevias)
        drawTextoLargo("Observaciones", historia.observaciones)

        // ── Pie de página ────────────────────────────────────────────────────────
        y = PAGE_HEIGHT - MARGIN - LINE_HEIGHT
        val paintPie = Paint().apply { color = Color.GRAY; textSize = 8f }
        canvas.drawLine(MARGIN, y - 6f, PAGE_WIDTH - MARGIN, y - 6f, paintLinea)
        canvas.drawText(
            "Documento generado por MediSign · ${historia.fecha}",
            MARGIN, y, paintPie
        )

        document.finishPage(page)

        // ── Guardar en caché ─────────────────────────────────────────────────────
        val dir  = File(context.cacheDir, "pdfs").also { it.mkdirs() }
        val file = File(dir, "historia_${historia.expediente}_${System.currentTimeMillis()}.pdf")
        file.outputStream().use { document.writeTo(it) }
        document.close()

        return file
    }

    private fun clasificarImc(imc: Double) = when {
        imc < 18.5 -> "Bajo peso"
        imc < 25.0 -> "Normal"
        imc < 30.0 -> "Sobrepeso"
        else       -> "Obesidad"
    }
}
