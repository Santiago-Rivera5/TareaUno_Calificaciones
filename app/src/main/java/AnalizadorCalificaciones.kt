class AnalizadorCalificaciones {

    var calificacion = mutableListOf<Float>()

    fun AgregarCalificaciones(calificaciones: Float)
    {
        calificacion.add(calificaciones)
    }

    fun Imprimir()
    {
        println("Las calificaciones capturadas son: ")
        for(i in 1..calificacion.size)
        {
            println("La calificacion numero: ${i} es: ${calificacion[i - 1]}")
        }
    }

    fun ContarReprobadas()
    {
        var reprobadas: Int=0
        for(i in calificacion)
        {
            if(i<7.0F)
            {
                reprobadas++
            }
        }
        println("El numero de calificaciones reprobadas es : ${reprobadas}")
    }

    fun ContarAprobadas()
    {
        var aprobadas: Int=0
        for(i in calificacion)
        {
            if(i>=7.0F)
            {
                aprobadas++
            }
        }
    }

    fun CalcularPromedio()
    {
        var cal=calificacion.average()
        var calf=String.format("%.2f",cal)
        println("El promedio de las calificacionees es : ${calf}")
    }

    fun ObtenerCalificacionMaxima()
    {
        var max=calificacion.maxOrNull()
        println("La calificacion maxima es: ${max}")
    }

    fun ObtenerCalificacionMinima()
    {
        var min=calificacion.minOrNull()
        println("La calificacion minima es: ${min}")
    }
}