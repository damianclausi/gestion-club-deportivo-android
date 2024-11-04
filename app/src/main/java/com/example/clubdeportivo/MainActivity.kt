package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        //se generan por defualt
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //método para capturar un Id -> findViewById del tipo Button
        val btnIngresar = findViewById<Button>(R.id.btnIngresar)

        //método click
        btnIngresar.setOnClickListener{
            // Intent me permitei ir de una Activiy a otra
            //le tengo que pasar el contexto en el que trabajo "this" y con que pantalal me voy a comunicar MenuPrincipal

            val intent = Intent(this,MenuPrincipal::class.java)
            startActivity(intent) //inicia el intent

        }


    }
}