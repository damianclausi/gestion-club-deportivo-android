package com.example.clubdeportivo

import android.content.Intent
import android.widget.Button
import android.os.Bundle
import android.widget.RadioButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AltaCliente : AppCompatActivity() {



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_alta_cliente)

        //rbFichaMedicaSi

        val rbFichaMedicaSi = findViewById<RadioButton>(R.id.rbFichaMedicaSi)
        val rbFichaMedicaNo = findViewById<RadioButton>(R.id.rbFichaMedicaNo)
        val bntInscribir =  findViewById<Button>(R.id.btnInscribir)

        bntInscribir.setOnClickListener(){
            if (rbFichaMedicaSi.isChecked){
                //libreria Toas que me permite ver el mensajito
                Toast.makeText(this,"Opción: Es Socio",Toast.LENGTH_SHORT).show()
            }else if(rbFichaMedicaNo.isChecked){
                Toast.makeText(this,"Opción: Es No Socio",Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(this,"Seleccione una opción para Socio",Toast.LENGTH_SHORT).show()
            }
        }


        //volver menú principal
        val btnAltaToPrincipalMenu = findViewById<AppCompatButton>(R.id.btnAltaToPrincipalMenu)
        btnAltaToPrincipalMenu.setOnClickListener {
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }


    }

}