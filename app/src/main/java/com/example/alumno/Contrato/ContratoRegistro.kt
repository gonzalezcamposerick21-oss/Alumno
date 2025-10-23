package com.example.alumno.Contrato

interface ContratoRegistro {
    interface Modelo {
        fun calcularMontoFinal(promedio: Float): Float
        fun validaMatricula(matricula: String): Boolean
        fun validaNombre(nombre: String): Boolean
        fun validaPromedio(promedio: Float): Boolean
        fun validaCarrera(carrera: String): Boolean
        fun obtenerDescuento(promedio: Float): Int
    }

    interface Vista {
        fun mostrarError(mensaje: String)
        fun navegarASegundaPantalla(nombre: String, carrera: String, promedio: Float, montoFinal: Float, descuento: Int)
    }

    interface Presentador {
        fun validarYEnviarDatos(matricula: String, nombre: String, promedio: String, carrera: String)
    }
}