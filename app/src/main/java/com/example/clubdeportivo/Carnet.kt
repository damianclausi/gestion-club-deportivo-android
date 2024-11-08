package com.example.clubdeportivo

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.pdf.PdfDocument
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.io.File
import java.io.FileOutputStream
import java.io.IOException

class Carnet : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_carnet)

        val btnBackCardToPrincipalMenu = findViewById<Button>(R.id.btnBackCardToPrincipalMenu)
        btnBackCardToPrincipalMenu.setOnClickListener {
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }

        val memberNumber = intent.getStringExtra("memberNumber") ?: return

        val dbHelper = ClubDeportivoDataBaseHelper(this)
        val socioData = dbHelper.getSocioData(memberNumber)

        if (socioData != null) {
            findViewById<TextView>(R.id.tvNumeroCarnet).text = "Carnet Socio #${socioData.id}"
            findViewById<TextView>(R.id.tvNombreApellido).text = socioData.nombre
            findViewById<TextView>(R.id.tvDocumento).text = socioData.documento
            findViewById<TextView>(R.id.tvDireccion).text = socioData.direccion
            findViewById<TextView>(R.id.tvFechaNacimiento).text = socioData.fechaNacimiento
            findViewById<TextView>(R.id.tvFechaIngreso).text = socioData.fechaIngreso
        } else {
            findViewById<TextView>(R.id.tvNombreApellido).text = "Socio no encontrado"
        }

        val btnGeneratePdf = findViewById<Button>(R.id.btnVoucher)

        btnGeneratePdf.setOnClickListener {
            val carnetLayout = findViewById<View>(R.id.flCarnetSocio) // Layout principal
            val pdfFile = createPdfFromView(carnetLayout)
            if (pdfFile != null) {
                sharePdf(pdfFile)
            } else {
                Toast.makeText(this, "Error al generar PDF", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun createPdfFromView(view: View): File? {
        // Captura la vista como bitmap
        val bitmap = getBitmapFromView(view)

        // Crear un archivo PDF en el almacenamiento externo
        val pdfDirPath = File(getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS), "ClubDeportivo")
        if (!pdfDirPath.exists()) pdfDirPath.mkdir()
        val pdfFile = File(pdfDirPath, "CarnetSocio.pdf")

        val document = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(bitmap.width, bitmap.height, 1).create()
        val page = document.startPage(pageInfo)
        val canvas = page.canvas
        canvas.drawBitmap(bitmap, 0f, 0f, null)
        document.finishPage(page)

        try {
            FileOutputStream(pdfFile).use { out ->
                document.writeTo(out)
            }
            document.close()
            Toast.makeText(this, "PDF generado en: ${pdfFile.absolutePath}", Toast.LENGTH_SHORT).show()
            return pdfFile
        } catch (e: IOException) {
            e.printStackTrace()
            return null
        }
    }

    private fun getBitmapFromView(view: View): Bitmap {
        // Mide y crea el bitmap en tamaño completo
        view.measure(
            View.MeasureSpec.makeMeasureSpec(view.width, View.MeasureSpec.EXACTLY),
            View.MeasureSpec.makeMeasureSpec(0, View.MeasureSpec.UNSPECIFIED)
        )
        view.layout(0, 0, view.measuredWidth, view.measuredHeight)
        val bitmap = Bitmap.createBitmap(view.measuredWidth, view.measuredHeight, Bitmap.Config.ARGB_8888)
        val canvas = android.graphics.Canvas(bitmap)
        view.draw(canvas)
        return bitmap
    }

    private fun sharePdf(pdfFile: File) {
        val uri = androidx.core.content.FileProvider.getUriForFile(this, "$packageName.fileprovider", pdfFile)
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        startActivity(Intent.createChooser(shareIntent, "Compartir PDF vía"))
    }
}
