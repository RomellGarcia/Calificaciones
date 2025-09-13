package com.example.calificaciones

fun main()
{
    val cal = Calificaciones()

    println("--Captura calificaciones--")
    for (i in 1..7)
    {
        println("Ingrese la calificacion ${i}")
        val calificacion = readln().toFloat()
        cal.colocarCalificacion(calificacion)
    }

    cal.imprimir()
    cal.calcularPromedio()
    cal.conteoReprobados()
    cal.conteoAprobados()
    cal.calificacionAlta()
    cal.calificacionBaja()
}