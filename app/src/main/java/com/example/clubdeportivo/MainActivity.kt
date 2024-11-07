package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var dbHelper: ClubDeportivoDataBaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        dbHelper = ClubDeportivoDataBaseHelper(this)

        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etPassword = findViewById<EditText>(R.id.etPassword)


        dbHelper = ClubDeportivoDataBaseHelper(this)

        val btnIngresar = findViewById<Button>(R.id.btnIngresar)
        btnIngresar.setOnClickListener {
            val username = findViewById<EditText>(R.id.etEmail).text.toString()
            val password = findViewById<EditText>(R.id.etPassword).text.toString()

            // Validamos al usuario y verificamos el rol
            if (dbHelper.validateUserAndCheckAdmin(username, password)) {
                // Pasamos el estado de admin como extra
                val intent = Intent(this, MenuPrincipal::class.java).apply {
                    //putExtra("isAdmin", dbHelper.isAdmin)
                    putExtra("isAdmin", App.isAdmin)
                }
                startActivity(intent)
            } else {
                Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show()
            }
        }


    }
}
