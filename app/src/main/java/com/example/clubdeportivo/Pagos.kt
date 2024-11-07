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
    private lateinit var btnVoucher: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pagos)

        val btnBackPaymentToPrincipalMenu = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBackPaymentToPrincipalMenu)
        btnBackPaymentToPrincipalMenu.setOnClickListener {
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }

        dbHelper = ClubDeportivoDataBaseHelper(this)

        // Vincular vistas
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
        btnVoucher = findViewById(R.id.btnVoucher)

        btnVoucher.visibility = View.GONE // Ocultar btnVoucher al inicio

        // Configurar Spinner inicialmente vacío
        spTipoActividad.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf(""))

        // Buscar cliente y configurar opciones de pago
        btnFind.setOnClickListener {
            val clientNumber = etClientNumber.text.toString().toIntOrNull()
            if (clientNumber != null) {
                btnVoucher.visibility = View.GONE // Ocultar btnVoucher al buscar un cliente nuevo
                findClientAndSetupPaymentOptions(clientNumber)
            } else {
                Toast.makeText(this, "Ingrese un número de cliente válido", Toast.LENGTH_SHORT).show()
            }
        }

        // Procesar el pago
        btnPay.setOnClickListener {
            if (processPayment()) {
                btnVoucher.visibility = View.VISIBLE // Mostrar btnVoucher después de un pago exitoso
            }
        }

        // Acción para el botón de comprobante
        btnVoucher.setOnClickListener {
            val intent = Intent(this, ComprobantePago::class.java).apply {
                putExtra("clientNumber", etClientNumber.text.toString())
                putExtra("nombreApellido", tvSQLSurnameName.text.toString())
                putExtra("tipoCliente", if (spTipoActividad.selectedItem.toString() == "FULL ACCESS") "Socio" else "No Socio")
                putExtra("actividad", spTipoActividad.selectedItem.toString())
                putExtra("fechaInscripcion", getCurrentDate())
                putExtra("fechaVencimiento", getSelectedVencimiento())
                putExtra("formaPago", getSelectedPaymentMethod())
                putExtra("precio", rbEfectivo.text.toString())
            }
            startActivity(intent)
            resetForm() // Restablecer el formulario después de generar el comprobante
        }
    }

    private fun findClientAndSetupPaymentOptions(clientNumber: Int) {
        val clientData = dbHelper.getClientData(clientNumber)

        if (clientData != null) {
            tvSQLSurnameName.text = "${clientData.apellido} ${clientData.nombre}"

            if (clientData.esSocio) {
                // Si es socio, configurar "FULL ACCESS" en Spinner y precio fijo de 25000
                val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf("FULL ACCESS"))
                spTipoActividad.adapter = adapter
                spTipoActividad.isEnabled = false // Deshabilita el spinner para socios
                rbEfectivo.text = "$25000"  // Asegura que el precio se mantenga en 25000 para socios
            } else {
                // Si no es socio, habilitar y cargar actividades en el spinner
                spTipoActividad.isEnabled = true
                loadActivitiesIntoSpinner()
            }
        } else {
            Toast.makeText(this, "Cliente no encontrado", Toast.LENGTH_SHORT).show()
        }
    }



    private fun loadActivitiesIntoSpinner() {
        val activities = dbHelper.getAvailableActivities()
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, activities.map { "${it.nombre} - $${it.costo}" })
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spTipoActividad.adapter = adapter

        spTipoActividad.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View, position: Int, id: Long) {
                // Actualizar precio en efectivo solo si el spinner está habilitado (no es socio)
                if (spTipoActividad.isEnabled) {
                    val selectedActivity = activities[position]
                    rbEfectivo.text = "$${selectedActivity.costo}" // Actualizar precio según la actividad
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                if (spTipoActividad.isEnabled) {
                    rbEfectivo.text = "" // Limpiar precio si no se selecciona nada
                }
            }
        }
    }

    private fun processPayment(): Boolean {
        val clientNumber = etClientNumber.text.toString().toIntOrNull()
        val selectedPaymentMethod = getSelectedPaymentMethod()

        if (clientNumber != null && selectedPaymentMethod.isNotEmpty()) {
            val isSocio = dbHelper.isSocio(clientNumber)
            val activity: String
            val cost: Float
            val fechaVencimiento: String

            if (isSocio) {
                activity = "FULL ACCESS"
                cost = 25000f
                fechaVencimiento = dbHelper.getOneMonthLaterDate()
                val success = dbHelper.insertPaymentCuota(clientNumber, activity, selectedPaymentMethod, cost, fechaVencimiento)
                if (success) {
                    Toast.makeText(this, "Pago registrado exitosamente en pagos_cuotas", Toast.LENGTH_SHORT).show()
                    return true
                } else {
                    Toast.makeText(this, "Error al registrar el pago en pagos_cuotas", Toast.LENGTH_SHORT).show()
                }
            } else {
                val selectedActivity = spTipoActividad.selectedItem.toString().split(" - ")[0]
                activity = selectedActivity
                cost = dbHelper.getActivityCost(selectedActivity) ?: 0f
                fechaVencimiento = dbHelper.getCurrentDate()
                val success = dbHelper.insertPaymentActividad(clientNumber, activity, selectedPaymentMethod, cost, fechaVencimiento)
                if (success) {
                    Toast.makeText(this, "Pago registrado exitosamente en pagos_actividades", Toast.LENGTH_SHORT).show()
                    return true
                } else {
                    Toast.makeText(this, "Error al registrar el pago en pagos_actividades", Toast.LENGTH_SHORT).show()
                }
            }
        } else {
            Toast.makeText(this, "Seleccione un método de pago válido", Toast.LENGTH_SHORT).show()
        }
        return false
    }

    private fun resetForm() {
        etClientNumber.text.clear()
        tvSQLSurnameName.text = ""
        spTipoActividad.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf(""))  // Spinner vacío
        rbEfectivo.text = "" // Limpiar precio efectivo
        rgPaymentMethod.clearCheck() // Limpiar selección de radio buttons
        btnVoucher.visibility = View.GONE // Ocultar btnVoucher
    }

    private fun getSelectedPaymentMethod(): String {
        return when (rgPaymentMethod.checkedRadioButtonId) {
            R.id.rbEfectivo -> "Efectivo"
            R.id.rbFee1 -> "Tarjeta - 1 cuota"
            R.id.rbFee3 -> "Tarjeta - 3 cuotas"
            R.id.rbFee6 -> "Tarjeta - 6 cuotas"
            else -> ""
        }
    }

    private fun getCurrentDate(): String {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH) + 1
        val day = calendar.get(Calendar.DAY_OF_MONTH)
        return "$year-${String.format("%02d", month)}-${String.format("%02d", day)}"
    }

    private fun getSelectedVencimiento(): String {
        return if (spTipoActividad.selectedItem.toString() == "FULL ACCESS") dbHelper.getOneMonthLaterDate() else getCurrentDate()
    }
}
