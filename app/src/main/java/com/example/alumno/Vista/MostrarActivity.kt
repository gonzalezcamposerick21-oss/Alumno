package com.example.alumno.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.text.DecimalFormat
import com.example.alumno.R  // Agregar esta línea manualmente

class MostrarActivity : AppCompatActivity() {

    private lateinit var tvNombre: TextView
    private lateinit var tvCarrera: TextView
    private lateinit var tvPromedio: TextView
    private lateinit var tvDescuento: TextView
    private lateinit var tvMontoFinal: TextView
    private lateinit var btnVolver: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mostrar)

        // Inicializar vistas
        tvNombre = findViewById(R.id.tvNombre)
        tvCarrera = findViewById(R.id.tvCarrera)
        tvPromedio = findViewById(R.id.tvPromedio)
        tvDescuento = findViewById(R.id.tvDescuento)
        tvMontoFinal = findViewById(R.id.tvMontoFinal)
        btnVolver = findViewById(R.id.btnVolver)

        // Recibir datos del Intent
        val nombre = intent.getStringExtra("NOMBRE") ?: ""
        val carrera = intent.getStringExtra("CARRERA") ?: ""
        val promedio = intent.getFloatExtra("PROMEDIO", 0f)
        val montoFinal = intent.getFloatExtra("MONTO_FINAL", 0f)
        val descuento = intent.getIntExtra("DESCUENTO", 0)

        // Formatear números
        val df = DecimalFormat("#.##")

        // Mostrar información
        tvNombre.text = "Nombre: $nombre"
        tvCarrera.text = "Carrera: $carrera"
        tvPromedio.text = "Promedio: ${df.format(promedio)}"

        if (descuento > 0) {
            tvDescuento.text = "Descuento aplicado: $descuento%"
        } else {
            tvDescuento.text = "Sin descuento aplicado"
        }

        tvMontoFinal.text = "Monto a pagar: $${df.format(montoFinal)} MXN"

        // Botón volver
        btnVolver.setOnClickListener {
            finish()
        }
    }
}