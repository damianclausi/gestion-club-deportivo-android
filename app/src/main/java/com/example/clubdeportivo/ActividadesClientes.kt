package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ActividadesClientes : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_actividades_clientes)

        val btnBackActivitiesToPrincipalMenu = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBackActivitiesToPrincipalMenu)
        btnBackActivitiesToPrincipalMenu.setOnClickListener {
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }

        // Instancia de la base de datos y obtención de datos formateados como lista de String
        val dbHelper = ClubDeportivoDataBaseHelper(this)
        val actividadesClientesList = dbHelper.getActividadesClientes()

        // Configuración de ArrayAdapter con la lista de String
        val listView = findViewById<ListView>(R.id.lvActividadesClientes)
        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, actividadesClientesList)
        listView.adapter = adapter
    }
}
