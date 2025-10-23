package com.example.alumno.Modelo

import com.example.alumno.Contrato.ContratoRegistro

class ModeloRegistro : ContratoRegistro.Modelo {

    private val MONTO_BASE = 1500f

    override fun calcularMontoFinal(promedio: Float): Float {
        return when {
            promedio >= 9.5f -> MONTO_BASE * 0.6f  // 40% descuento = paga 60%
            promedio >= 8.5f -> MONTO_BASE * 0.8f  // 20% descuento = paga 80%
            else -> MONTO_BASE
        }
    }

    override fun obtenerDescuento(promedio: Float): Int {
        return when {
            promedio >= 9.5f -> 40
            promedio >= 8.5f -> 20
            else -> 0
        }
    }

    override fun validaMatricula(matricula: String): Boolean {
        return matricula.isNotBlank() && matricula.length >= 6
    }

    override fun validaNombre(nombre: String): Boolean {
        return nombre.isNotBlank() && nombre.length >= 3
    }

    override fun validaPromedio(promedio: Float): Boolean {
        return promedio in 0.0f..10.0f
    }

    override fun validaCarrera(carrera: String): Boolean {
        return carrera.isNotBlank() && carrera != "Seleccione una carrera"
    }
}