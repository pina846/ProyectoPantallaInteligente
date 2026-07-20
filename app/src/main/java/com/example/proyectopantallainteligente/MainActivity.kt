package com.example.proyectopantallainteligente

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var txtEstado: TextView
    private lateinit var txtMensaje: TextView
    private lateinit var txtHora: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        txtEstado = findViewById(R.id.txtEstado)
        txtMensaje = findViewById(R.id.txtMensaje)
        txtHora = findViewById(R.id.txtHora)

        // Valores iniciales
        txtEstado.text = "Esperando conexión..."
        txtMensaje.text = "No se ha recibido información."
        txtHora.text = "--:--:--"

        /*
            Aquí posteriormente llegará la información
            desde la API REST.
        */
    }

    fun actualizarPantalla(mensaje: String) {

        txtEstado.text = "Conectado"

        txtMensaje.text = mensaje

        val formatoHora =
            SimpleDateFormat("HH:mm:ss", Locale.getDefault())

        txtHora.text = formatoHora.format(Date())
    }
}