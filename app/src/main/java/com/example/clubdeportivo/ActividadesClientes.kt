package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ActividadesClientes : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividades_clientes)


        val btnBackActivitiesToPrincipalMenu = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBackActivitiesToPrincipalMenu)
        btnBackActivitiesToPrincipalMenu.setOnClickListener{
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }

    }
}