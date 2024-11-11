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

        // Formato de salida
        val formattedList = clientesMorosos.map { cliente ->
            val diasMora = cliente.diasMora.toString().padStart(0)
            val idCliente = cliente.clienteId.toString().padStart(15)
            val nombreCompleto = cliente.nombreCompleto.padEnd(25)

            // Concatenar en el orden deseado
            "$diasMora$idCliente\t\t\t\t\t\t\t\t\t\t\t\t$nombreCompleto"
        }

        // Mostrar en la lista
        listaMorosos.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, formattedList)
    }
}
