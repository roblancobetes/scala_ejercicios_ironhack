@main def Horario(): Unit = {

    val tablaHorario: Array[Array[String]] = Array(
        Array("Horario", "Mañana", "Tarde", "Noche"),
        Array("Lunes", "turno", "libre", "libre"),
        Array("Martes", "turno", "libre", "libre"),
        Array("Miércoles", "libre", "turno", "libre"),
        Array("Jueves", "libre", "libre", "turno"),
        Array("Viernes", "libre", "libre", "turno"))

    val listaTurnos = tablaHorario
            .drop(1)
            .map(_.drop(1))
            .flatten

    val (cumplimiento,libres) = listaTurnos.foldLeft((true,2)){

        case ((false,libres),_) => (false,libres)

        case ((true, libres), "libre") => (true, libres + 1)

        case ((true, libres), "turno") => if (libres <2) (false, 10) else (true, 0)

    }
    
    println(cumplimiento)

    

}