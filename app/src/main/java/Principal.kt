fun main ()
{
    val calificaciones = AnalizadorCalificaciones()

    println("Captura las calificaciones")
    for(i in 1..7)
    {
        println("Captura la califiacion : ${i}")
        val calificacion = readln().toFloat()
        calificaciones.AgregarCalificaciones(calificacion)
    }

    calificaciones.Imprimir()
    println("PROMEDIO: ")
    calificaciones.CalcularPromedio()

    println("REPROBADAS: ")
    calificaciones.ContarReprobadas()

    println("APROBADAS: ")
    calificaciones.ContarAprobadas()

    println("CALIFICACION MAXIMA: ")
    calificaciones.ObtenerCalificacionMaxima()

    println("CALIFICACION MINIMA: ")
    calificaciones.ObtenerCalificacionMinima()
}