package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Carnet : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_carnet)

        val btnBackCardToPrincipalMenu = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBackCardToPrincipalMenu)
        btnBackCardToPrincipalMenu.setOnClickListener{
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
            // Manejo del caso donde el socio no existe
            findViewById<TextView>(R.id.tvNombreApellido).text = "Socio no encontrado"
        }

        //compartir
        // Inicializa el botón de compartir
        val btnVoucher = findViewById<Button>(R.id.btnVoucher)

        // Obtén los datos que deseas compartir
        val numeroCarnet = findViewById<TextView>(R.id.tvNumeroCarnet).text.toString()
        val nombreApellido = findViewById<TextView>(R.id.tvNombreApellido).text.toString()
        val documento = findViewById<TextView>(R.id.tvDocumento).text.toString()
        val direccion = findViewById<TextView>(R.id.tvDireccion).text.toString()
        val fechaNacimiento = findViewById<TextView>(R.id.tvFechaNacimiento).text.toString()
        val fechaIngreso = findViewById<TextView>(R.id.tvFechaIngreso).text.toString()

        // Acción del botón para compartir
        btnVoucher.setOnClickListener {
            // Construye el mensaje que deseas compartir
            val shareMessage = """
                Club Deportivo
                Número de Carnet: $numeroCarnet
                Nombre y Apellido: $nombreApellido
                Documento: $documento
                Dirección: $direccion
                Fecha de Nacimiento: $fechaNacimiento
                Fecha de Ingreso: $fechaIngreso
            """.trimIndent()

            // Configura el Intent de compartir
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, shareMessage)
                type = "text/plain"
            }

            // Inicia el Intent
            startActivity(Intent.createChooser(shareIntent, "Compartir comprobante vía"))
        }

    }
}