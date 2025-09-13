package com.example.calificaciones

class Calificaciones {
    var calificaciones = mutableListOf<Float>()
    fun colocarCalificacion(calificacion : Float)
    {
        calificaciones.add(calificacion)
    }

    fun imprimir()
    {
        println("Las caclificaciones ingresadas son:")

        for (i in 1..calificaciones.size)
        {
            println("La calificacion numero ${i} es : ${calificaciones[i-1]}")
        }
    }

    fun calcularPromedio()
    {
        var calif=calificaciones.average()
        var cal = String.format("%.2f",calif)
        println("El promedio de las calificaciones es: ${cal}")
    }
    fun conteoReprobados()
    {
        var reprobados: Int = 0
        for (i in calificaciones)
        {
            if (i<7.0f)
                reprobados++
        }
        println("el numero de calificaciones reprobadas es : ${reprobados}")
    }

    fun conteoAprobados() {
        var aprobados: Int = 0
        for (i in calificaciones) {
            if (i >= 7.0f)
                aprobados++
        }
        println("el numero de calificaciones aprobadas es : ${aprobados}")
    }
    fun calificacionAlta()
    {
        var max = calificaciones.maxOrNull()
        println("La calificacion mas alta es: ${max}")
    }

    fun calificacionBaja()
    {
        var min = calificaciones.minOrNull()
        println("La calificacion mas baja es: ${min}")
    }
}