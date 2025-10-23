package com.example.alumno.Presentador

import com.example.alumno.Contrato.ContratoRegistro

class PresentadorRegistro(
    private val vista: ContratoRegistro.Vista,
    private val modelo: ContratoRegistro.Modelo
) : ContratoRegistro.Presentador {

    override fun validarYEnviarDatos(matricula: String, nombre: String, promedio: String, carrera: String) {

        // Validar matrícula
        if (!modelo.validaMatricula(matricula)) {
            vista.mostrarError("La matrícula debe tener al menos 6 caracteres")
            return
        }

        // Validar nombre
        if (!modelo.validaNombre(nombre)) {
            vista.mostrarError("El nombre debe tener al menos 3 caracteres")
            return
        }

        // Validar promedio vacío
        if (promedio.isBlank()) {
            vista.mostrarError("Debe ingresar el promedio")
            return
        }

        // Convertir promedio a Float
        val promedioFloat = promedio.toFloatOrNull()
        if (promedioFloat == null) {
            vista.mostrarError("El promedio debe ser un número válido")
            return
        }

        // Validar rango del promedio
        if (!modelo.validaPromedio(promedioFloat)) {
            vista.mostrarError("El promedio debe estar entre 0 y 10")
            return
        }

        // Validar carrera
        if (!modelo.validaCarrera(carrera)) {
            vista.mostrarError("Debe seleccionar una carrera")
            return
        }

        // Calcular monto final y descuento
        val montoFinal = modelo.calcularMontoFinal(promedioFloat)
        val descuento = modelo.obtenerDescuento(promedioFloat)

        // Navegar a la segunda pantalla
        vista.navegarASegundaPantalla(nombre, carrera, promedioFloat, montoFinal, descuento)
    }
}