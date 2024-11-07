package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ComprobantePago : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_comprobante_pago)

        val btnBackComprobanteToPrincipalMenu = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBackComprobanteToPrincipalMenu)
        btnBackComprobanteToPrincipalMenu.setOnClickListener{
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }



    }
}