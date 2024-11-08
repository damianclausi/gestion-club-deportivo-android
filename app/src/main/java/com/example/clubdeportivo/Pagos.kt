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

    // Variables para almacenar datos del cliente
    private var clienteNombreCompleto: String = ""
    private var clienteId: String = ""
    private var tipoCliente: String = ""
    private var tipoActividad: String = ""
    private var fechaInscripcion: String = ""
    private var fechaVencimiento: String = ""
    private var total: String = ""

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
        btnVoucher = findViewById(R.id.btnVoucher)

        // Ocultar btnVoucher inicialmente
        btnVoucher.visibility = View.GONE

        // Configurar Spinner inicialmente vacío
        spTipoActividad.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf(""))

        // Buscar cliente y configurar opciones de pago
        btnFind.setOnClickListener {
            btnVoucher.visibility = View.GONE // Ocultar btnVoucher en cada nueva búsqueda
            val clientNumber = etClientNumber.text.toString().toIntOrNull()
            if (clientNumber != null) {
                findClientAndSetupPaymentOptions(clientNumber)
            } else {
                Toast.makeText(this, "Ingrese un número de cliente válido", Toast.LENGTH_SHORT).show()
            }
        }

        // Procesar el pago
        btnPay.setOnClickListener {
            if (processPayment()) {
                // Hacer visible el botón de comprobante después de un pago exitoso
                btnVoucher.visibility = View.VISIBLE
            }
        }

        // Acción para el botón de comprobante
        // Acción para el botón de comprobante
        btnVoucher.setOnClickListener {
            val intent = Intent(this, ComprobantePago::class.java).apply {
                putExtra("nombreYApellido", clienteNombreCompleto)  // Cambiar clave a "nombreYApellido"
                putExtra("idCliente", clienteId)
                putExtra("tipoCliente", tipoCliente)
                putExtra("tipoActividad", tipoActividad)
                putExtra("fechaInscripcion", fechaInscripcion)
                putExtra("fechaVencimiento", fechaVencimiento)
                putExtra("total", total)
                putExtra("formaDePago", getSelectedPaymentMethod())
            }
            startActivity(intent)
            resetForm() // Restablecer el formulario después de generar el comprobante
        }

    }

    private fun findClientAndSetupPaymentOptions(clientNumber: Int) {
        val clientData = dbHelper.getClientData(clientNumber)

        if (clientData != null) {
            clienteNombreCompleto = "${clientData.apellido} ${clientData.nombre}"
            tvSQLSurnameName.text = clienteNombreCompleto
            clienteId = clientNumber.toString()

            if (clientData.esSocio) {
                tipoCliente = "Socio"
                val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf("FULL ACCESS"))
                spTipoActividad.adapter = adapter
                tipoActividad = "FULL ACCESS"
                rbEfectivo.text = "$25000"
                total = "25000"
            } else {
                tipoCliente = "No Socio"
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
                val selectedActivity = activities[position]
                tipoActividad = selectedActivity.nombre
                rbEfectivo.text = "$${selectedActivity.costo}"
                total = selectedActivity.costo.toString()
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                rbEfectivo.text = ""
                total = ""
            }
        }
    }

    private fun processPayment(): Boolean {
        val clientNumber = etClientNumber.text.toString().toIntOrNull()
        val selectedPaymentMethod = getSelectedPaymentMethod()

        if (clientNumber != null && selectedPaymentMethod.isNotEmpty()) {
            val isSocio = dbHelper.isSocio(clientNumber)
            fechaInscripcion = getCurrentDate()

            if (isSocio) {
                fechaVencimiento = dbHelper.getOneMonthLaterDate()
                val success = dbHelper.insertPaymentCuota(clientNumber, tipoActividad, selectedPaymentMethod, total.toFloat(), fechaVencimiento)
                if (success) {
                    Toast.makeText(this, "Pago registrado exitosamente en pagos_cuotas", Toast.LENGTH_SHORT).show()
                    return true
                } else {
                    Toast.makeText(this, "Error al registrar el pago en pagos_cuotas", Toast.LENGTH_SHORT).show()
                }
            } else {
                // Obtener el ID de la actividad basándote en el nombre de la actividad
                val idActividad = dbHelper.getActivityIdByName(tipoActividad)
                // Obtener el ID de No Socio utilizando el clientNumber
                val idNoSocio = dbHelper.getNoSocioIdByClientNumber(clientNumber)

                if (idActividad != null && idNoSocio != null) {
                    fechaVencimiento = fechaInscripcion
                    val success = dbHelper.insertPaymentActividad(idNoSocio, idActividad, tipoActividad, selectedPaymentMethod, total.toFloat(), fechaVencimiento)
                    if (success) {
                        Toast.makeText(this, "Pago registrado exitosamente en pagos_actividades", Toast.LENGTH_SHORT).show()
                        return true
                    } else {
                        Toast.makeText(this, "Error al registrar el pago en pagos_actividades", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this, "Error: Actividad o No Socio no encontrado", Toast.LENGTH_SHORT).show()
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
        spTipoActividad.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, listOf(""))  // Limpiar Spinner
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
}
