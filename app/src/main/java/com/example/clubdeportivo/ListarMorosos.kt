package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ListarMorosos : AppCompatActivity() {
    private lateinit var dbHelper: ClubDeportivoDataBaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_listar_morosos)

        val btnBackMorososToPrincipalMenu = findViewById<Button>(R.id.btnBackMorososToPrincipalMenu)
        btnBackMorososToPrincipalMenu.setOnClickListener {
            // Regresa al menú principal
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }

        dbHelper = ClubDeportivoDataBaseHelper(this)
        val listaMorosos = findViewById<ListView>(R.id.listaMorosos)

        // Obtener clientes morosos desde la base de datos
        val clientesMorosos = dbHelper.obtenerClientesMorosos()

        // Determinar ancho máximo de "Apellido y Nombre" para centrar
        val maxNombreLength = clientesMorosos.maxOfOrNull { it.nombreCompleto.length } ?: 0
        val totalWidth = 50  // Ajusta el ancho total para centrar mejor

        val formattedList = clientesMorosos.map { cliente ->
            val idCliente = cliente.clienteId.toString().padEnd(10)
            val nombreCompleto = cliente.nombreCompleto

            // Calcular espacios para centrar "Apellido y Nombre"
            val spacesToCenter = (totalWidth - maxNombreLength) / 2
            val nombreCompletoFormatted = " ".repeat(spacesToCenter) + nombreCompleto.padEnd(maxNombreLength)

            // Alinear "Días" más hacia el margen derecho usando tabs adicionales
            val diasMora = "\t\t\t\t\t\t\t" + cliente.diasMora.toString().padStart(10)  // Añadir dos tabs antes de "Días"

            // Concatenar en el formato final
            "$idCliente$nombreCompletoFormatted$diasMora"
        }

        // Mostrar en la lista
        listaMorosos.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, formattedList)
    }
}
