package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Pagos : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_pagos)

        //Comprobante Pago
        val btnVoucher = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnVoucher)
        btnVoucher.setOnClickListener{
            val intent = Intent(this, ComprobantePago::class.java)
            startActivity(intent)
        }

        val btnBackPaymentToPrincipalMenu = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBackPaymentToPrincipalMenu)
        btnBackPaymentToPrincipalMenu.setOnClickListener{
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }


    }






}