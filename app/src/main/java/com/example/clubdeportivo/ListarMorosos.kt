package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ListarMorosos : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_listar_morosos)


        val btnBackMorososToPrincipalMenu = findViewById<Button>(R.id.btnBackMorososToPrincipalMenu)
        btnBackMorososToPrincipalMenu.setOnClickListener{
            //le tengo que pasar el contexto en el que trabajo "this"
            val intent = Intent(this,MenuPrincipal::class.java)
            startActivity(intent)

        }
    }
}