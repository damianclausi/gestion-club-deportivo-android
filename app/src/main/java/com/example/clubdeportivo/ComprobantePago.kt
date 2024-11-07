package com.example.clubdeportivo

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.AppCompatButton

class ComprobantePago : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_comprobante_pago)

        // Recuperar los valores pasados desde la actividad anterior
        val nombreYApellido = intent.getStringExtra("nombreYApellido")
        val idCliente = intent.getStringExtra("idCliente")
        val tipoCliente = intent.getStringExtra("tipoCliente")
        val tipoActividad = intent.getStringExtra("tipoActividad")
        val fechaInscripcion = intent.getStringExtra("fechaInscripcion")
        val fechaVencimiento = intent.getStringExtra("fechaVencimiento")
        val formaDePago = intent.getStringExtra("formaDePago")
        val total = intent.getStringExtra("total")

        // Configurar las vistas con los valores recibidos
        findViewById<TextView>(R.id.tvComprobanteNombreyApellido).text = nombreYApellido
        findViewById<TextView>(R.id.tvComprobanteId).text = idCliente
        findViewById<TextView>(R.id.tvComprobanteTipoCliente).text = tipoCliente
        findViewById<TextView>(R.id.tvComprobanteActividad).text = tipoActividad
        findViewById<TextView>(R.id.tvComprobanteFechaInsripcion).text = fechaInscripcion
        findViewById<TextView>(R.id.tvComprobanteFechaVencimiento).text = fechaVencimiento
        findViewById<TextView>(R.id.tvComprobanteFormaDePago).text = formaDePago
        findViewById<TextView>(R.id.tvComprobantePrecio).text = total

        // Botón para regresar al menú principal
        val btnBackComprobanteToPrincipalMenu = findViewById<AppCompatButton>(R.id.btnBackComprobanteToPrincipalMenu)
        btnBackComprobanteToPrincipalMenu.setOnClickListener {
            val intent = Intent(this, MenuPrincipal::class.java)
            startActivity(intent)
        }

        // Botón para compartir el comprobante
        val btnShare = findViewById<AppCompatButton>(R.id.btnShare)
        btnShare.setOnClickListener {
            // Lógica para compartir el comprobante
            val shareIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, "Comprobante de Pago\n\nCliente: $nombreYApellido\nID Cliente: $idCliente\n" +
                        "Tipo de Cliente: $tipoCliente\nActividad: $tipoActividad\nFecha de Inscripción: $fechaInscripcion\n" +
                        "Fecha de Vencimiento: $fechaVencimiento\nForma de Pago: $formaDePago\nTotal: $total")
                type = "text/plain"
            }
            startActivity(Intent.createChooser(shareIntent, "Compartir comprobante de pago"))
        }
    }
}
