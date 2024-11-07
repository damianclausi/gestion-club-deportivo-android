package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MenuPrincipal : AppCompatActivity() {

    private lateinit var dbHelper: ClubDeportivoDataBaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_principal)

        val btnActivities = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnActivities)
        btnActivities.setOnClickListener{
            val intent = Intent(this, ActividadesClientes::class.java)
            startActivity(intent)
        }



        //Alta Cliente

        val btnSignUp = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnSignUp)
        btnSignUp.setOnClickListener{
            // Ir a la actividad Pagos
            val intent = Intent(this, AltaCliente::class.java)
            startActivity(intent)
        }

        // Botón Buscar Carnet
        val btnFindCard = findViewById<ImageView>(R.id.ivFindCard)
        btnFindCard.setOnClickListener{
            // Ir a la actividad Pagos
            val intent = Intent(this, Carnet::class.java)
            startActivity(intent)
        }


        // Botón Pagos
        val btnPayments = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnPayments)
        btnPayments.setOnClickListener{
            // Ir a la actividad Pagos
            val intent = Intent(this, Pagos::class.java)
            startActivity(intent)
        }
        //LISTAR MOROSOS
        val btnDebtors = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnDebtors)
        btnDebtors.setOnClickListener{
            val intent = Intent(this, ListarMorosos::class.java)
            startActivity(intent)
        }


        // Botón para salir (volver a la MainActivity)
        val btnExit = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnExit)
        btnExit.setOnClickListener{
            // Volver a la actividad principal (login o pantalla de inicio)
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }


        val etMemberNumber = findViewById<EditText>(R.id.etMemberNumber)
        val ivFindCard = findViewById<ImageView>(R.id.ivFindCard)

        ivFindCard.setOnClickListener {
            val memberNumber = etMemberNumber.text.toString()
            if (memberNumber.isNotEmpty()) {
                val intent = Intent(this, Carnet::class.java)
                intent.putExtra("memberNumber", memberNumber)
                startActivity(intent)
            } else {
                // Manejo de caso donde el número de socio está vacío
                etMemberNumber.error = "Por favor, ingrese el número de socio"
            }
        }

        dbHelper = ClubDeportivoDataBaseHelper(this)

        //val btnDebtors = findViewById<Button>(R.id.btnDebtors)

        // Recibir el estado de admin desde el Intent
        val isAdmin = intent.getBooleanExtra("isAdmin", false)

        // Verificar si el usuario es administrador para mostrar o ocultar el botón
        if (!isAdmin) {
            btnDebtors.visibility = View.GONE  // Ocultar el botón si el usuario no es admin
            Toast.makeText(this, "Debe ser administrador para ver los morosos", Toast.LENGTH_SHORT).show()
        }


    }
}