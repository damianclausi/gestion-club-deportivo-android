package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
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

    }
}