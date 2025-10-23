package com.example.alumno.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.alumno.Contrato.ContratoRegistro
import com.example.alumno.Modelo.ModeloRegistro
import com.example.alumno.Presentador.PresentadorRegistro
import com.example.alumno.R

class MainActivity : AppCompatActivity(), ContratoRegistro.Vista {

    private lateinit var etMatricula: EditText
    private lateinit var etNombre: EditText
    private lateinit var etPromedio: EditText
    private lateinit var spinnerCarrera: Spinner
    private lateinit var btnEnviar: Button

    private lateinit var presentador: PresentadorRegistro

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar MVP
        val modelo = ModeloRegistro()
        presentador = PresentadorRegistro(this, modelo)

        // Inicializar vistas
        etMatricula = findViewById(R.id.etMatricula)
        etNombre = findViewById(R.id.etNombre)
        etPromedio = findViewById(R.id.etPromedio)
        spinnerCarrera = findViewById(R.id.spinnerCarrera)
        btnEnviar = findViewById(R.id.btnEnviar)

        // Configurar Spinner con carreras
        configurarSpinner()

        // Configurar botón enviar
        btnEnviar.setOnClickListener {
            val matricula = etMatricula.text.toString()
            val nombre = etNombre.text.toString()
            val promedio = etPromedio.text.toString()
            val carrera = spinnerCarrera.selectedItem.toString()

            presentador.validarYEnviarDatos(matricula, nombre, promedio, carrera)
        }
    }

    private fun configurarSpinner() {
        val carreras = arrayOf(
            "Seleccione una carrera",
            "NEGOCIOS Y MERCADOTECNIA",
            "INGENIERÍA MECÁNICA",
            "GASTRONOMÍA",
            "ADMINISTRACIÓN",
            "CONTADURÍA",
            "INGENIERÍA EN TECNOLOGÍAS DE LA INFORMACIÓN E INNOVACIÓN DIGITAL",
            "INGENIERÍA CIVIL",
            "INGENIERÍA EN AGROBIOTECNOLOGÍA",
            "INGENIERÍA EN ALIMENTOS",
            "INGENIERÍA MECATRÓNICA"

        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            carreras
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCarrera.adapter = adapter
    }

    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun navegarASegundaPantalla(
        nombre: String,
        carrera: String,
        promedio: Float,
        montoFinal: Float,
        descuento: Int
    ) {
        val intent = Intent(this, MostrarActivity::class.java).apply {
            putExtra("NOMBRE", nombre)
            putExtra("CARRERA", carrera)
            putExtra("PROMEDIO", promedio)
            putExtra("MONTO_FINAL", montoFinal)
            putExtra("DESCUENTO", descuento)
        }
        startActivity(intent)
    }
}