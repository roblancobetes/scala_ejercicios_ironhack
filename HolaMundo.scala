object HolaMundo {

    def main(args: Array[String]):Unit = {

        val edad = args(0).toInt

        val nombre = args(1)

        if (edad > 18) {

         println(s"Hola $nombre eres mayor de edad") 
        
        }

        else println(s"Hola $nombre eres menor de edad")

        }

    }