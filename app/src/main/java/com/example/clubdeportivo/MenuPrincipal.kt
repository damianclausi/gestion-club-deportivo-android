package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuPrincipal : AppCompatActivity() {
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
        val btnFindCard = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnFindCard)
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




    }
}