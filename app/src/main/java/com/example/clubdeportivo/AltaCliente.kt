package com.example.clubdeportivo

import android.app.DatePickerDialog
import android.content.Intent
import android.widget.Button
import android.os.Bundle
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton
import java.util.Calendar

class AltaCliente : AppCompatActivity() {

    private lateinit var dbHelper: ClubDeportivoDataBaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_alta_cliente)

        val btnAltaToPrincipalMenu = findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnAltaToPrincipalMenu)
        btnAltaToPrincipalMenu.setOnClickListener {
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }

        dbHelper = ClubDeportivoDataBaseHelper(this)

        val etNombre = findViewById<EditText>(R.id.etNombre)
        val etApellido = findViewById<EditText>(R.id.etApellido)
        val etDocumento = findViewById<EditText>(R.id.etDocumento)
        val etFechaNacimiento = findViewById<EditText>(R.id.etFechaNacimiento)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etDireccion = findViewById<EditText>(R.id.etDireccion)
        val etTelefono = findViewById<EditText>(R.id.etTelefono)
        val rgEsSocio = findViewById<RadioGroup>(R.id.rgEsSocio)
        val rgFichaMedica = findViewById<RadioGroup>(R.id.rgFichaMedica)
        val btnInscribir = findViewById<Button>(R.id.btnInscribir)

        btnInscribir.setOnClickListener {
            val nombre = etNombre.text.toString()
            val apellido = etApellido.text.toString()
            val documento = etDocumento.text.toString().toIntOrNull() ?: 0
            val fechaNacimiento = etFechaNacimiento.text.toString()
            val email = etEmail.text.toString()
            val direccion = etDireccion.text.toString()
            val telefono = etTelefono.text.toString()
            val esSocio = rgEsSocio.checkedRadioButtonId == R.id.rbEsSocioSi
            val tieneFichaMedica = rgFichaMedica.checkedRadioButtonId == R.id.rbFichaMedicaSi

            val idCliente = dbHelper.insertCliente(nombre, apellido, documento, direccion, fechaNacimiento, tieneFichaMedica)

            if (idCliente != -1L) {
                if (esSocio) {
                    dbHelper.insertSocio(idCliente.toInt())
                } else {
                    dbHelper.insertNoSocio(idCliente.toInt())
                }
                Toast.makeText(this, "Cliente registrado exitosamente", Toast.LENGTH_SHORT).show()
                clearForm() // Llamada para limpiar el formulario
            } else {
                Toast.makeText(this, "Error al registrar el cliente", Toast.LENGTH_SHORT).show()
            }
        }

        etFechaNacimiento.setOnClickListener {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    val formattedDate = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear)
                    etFechaNacimiento.setText(formattedDate)
                },
                year,
                month,
                day
            )
            datePickerDialog.show()
        }
    }

    // Método para limpiar el formulario
    private fun clearForm() {
        findViewById<EditText>(R.id.etNombre).text.clear()
        findViewById<EditText>(R.id.etApellido).text.clear()
        findViewById<EditText>(R.id.etDocumento).text.clear()
        findViewById<EditText>(R.id.etFechaNacimiento).text.clear()
        findViewById<EditText>(R.id.etEmail).text.clear()
        findViewById<EditText>(R.id.etDireccion).text.clear()
        findViewById<EditText>(R.id.etTelefono).text.clear()
        findViewById<RadioGroup>(R.id.rgEsSocio).clearCheck()
        findViewById<RadioGroup>(R.id.rgFichaMedica).clearCheck()
    }
}
