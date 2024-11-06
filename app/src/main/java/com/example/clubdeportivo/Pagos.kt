package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class Pagos : AppCompatActivity() {

    private lateinit var dbHelper: ClubDeportivoDataBaseHelper
    private lateinit var etClientNumber: EditText
    private lateinit var tvSQLSurnameName: TextView
    private lateinit var spTipoActividad: Spinner
    private lateinit var rgPaymentMethod: RadioGroup
    private lateinit var rbEfectivo: RadioButton
    private lateinit var rbFee1: RadioButton
    private lateinit var rbFee3: RadioButton
    private lateinit var rbFee6: RadioButton
    private lateinit var btnFind: Button
    private lateinit var btnPay: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pagos)

        val btnBackPaymentToPrincipalMenu = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBackPaymentToPrincipalMenu)
        btnBackPaymentToPrincipalMenu.setOnClickListener {
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }

        dbHelper = ClubDeportivoDataBaseHelper(this)

        // Vinculación de vistas
        etClientNumber = findViewById(R.id.etClientNumber)
        tvSQLSurnameName = findViewById(R.id.tvSQLSurnameName)
        spTipoActividad = findViewById(R.id.spTipoActividad)
        rgPaymentMethod = findViewById(R.id.rgPaymentMethod)
        rbEfectivo = findViewById(R.id.rbEfectivo)
        rbFee1 = findViewById(R.id.rbFee1)
        rbFee3 = findViewById(R.id.rbFee3)
        rbFee6 = findViewById(R.id.rbFee6)
        btnFind = findViewById(R.id.btnFind)
        btnPay = findViewById(R.id.btnPay)

        // Configurar botones de cuotas de tarjeta
        rbFee1.text = "1 cuota"
        rbFee3.text = "3 cuotas"
        rbFee6.text = "6 cuotas"

        // Acción para encontrar cliente
        btnFind.setOnClickListener {
            val clientNumber = etClientNumber.text.toString().toIntOrNull()
            if (clientNumber != null) {
                findClientAndSetupPaymentOptions(clientNumber)
            } else {
                Toast.makeText(this, "Ingrese un número de cliente válido", Toast.LENGTH_SHORT).show()
            }
        }

        // Acción para procesar el pago
        btnPay.setOnClickListener {
            processPayment()
        }
    }

    private fun findClientAndSetupPaymentOptions(clientNumber: Int) {
        val clientData = dbHelper.getClientData(clientNumber)

        if (clientData != null) {
            tvSQLSurnameName.text = "${clientData.apellido} ${clientData.nombre}"

            if (clientData.esSocio) {
                spTipoActividad.isEnabled = false
                spTipoActividad.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf("FULL ACCESS"))
                rbEfectivo.text = "$25000"  // Precio para socios
            } else {
                spTipoActividad.isEnabled = true
                loadActivitiesIntoSpinner()
            }
        } else {
            Toast.makeText(this, "Cliente no encontrado", Toast.LENGTH_SHORT).show()
        }
    }

    private fun processPayment() {
        val clientNumber = etClientNumber.text.toString().toIntOrNull()
        val selectedPaymentMethod = when (rgPaymentMethod.checkedRadioButtonId) {
            R.id.rbEfectivo -> "Efectivo"
            R.id.rbFee1 -> "Tarjeta - 1 cuota"
            R.id.rbFee3 -> "Tarjeta - 3 cuotas"
            R.id.rbFee6 -> "Tarjeta - 6 cuotas"
            else -> ""
        }

        if (clientNumber != null && selectedPaymentMethod.isNotEmpty()) {
            val isSocio = dbHelper.isSocio(clientNumber)
            val activity: String
            val cost: Float

            if (isSocio) {
                activity = "FULL ACCESS"
                cost = 25000f
                val success = dbHelper.insertPaymentCuota(clientNumber, activity, selectedPaymentMethod, cost)
                if (success) {
                    Toast.makeText(this, "Pago registrado exitosamente en pagos_cuotas", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Error al registrar el pago en pagos_cuotas", Toast.LENGTH_SHORT).show()
                }
            } else {
                val selectedActivity = spTipoActividad.selectedItem.toString().split(" - ")[0]
                activity = selectedActivity
                cost = dbHelper.getActivityCost(selectedActivity) ?: 0f
                val success = dbHelper.insertPaymentActividad(clientNumber, activity, selectedPaymentMethod, cost)
                if (success) {
                    Toast.makeText(this, "Pago registrado exitosamente en pagos_actividades", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(this, "Error al registrar el pago en pagos_actividades", Toast.LENGTH_SHORT).show()
                }
            }
        } else {
            Toast.makeText(this, "Seleccione un método de pago válido", Toast.LENGTH_SHORT).show()
        }
    }

    private fun loadActivitiesIntoSpinner() {
        val activities = dbHelper.getAvailableActivities()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, activities.map { "${it.nombre} - $${it.costo}" })
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spTipoActividad.adapter = adapter

        spTipoActividad.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View, position: Int, id: Long) {
                val selectedActivity = activities[position]
                rbEfectivo.text = "$${selectedActivity.costo}" // Actualiza el precio en efectivo basado en la actividad
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                rbEfectivo.text = ""
            }
        }
    }
}
