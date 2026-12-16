import scala.util.Random
import scala.io.StdIn.readInt

object JuegoNumero {

    def main(args: Array[String]):Unit = {

        val numeroSecreto:Int = Random.between(0,101) // Elegimos un entero entre 0 y 100

        var numIntentos = 1

        var intento = -1

        while (intento != numeroSecreto) {

        println("Introduce un número entre 0 y 100: ")

        intento = readInt()

        numIntentos += 1

        if (numeroSecreto < intento) {

            println("El número que buscas es menor")

        }

        else if (numeroSecreto > intento) {

            println("El número que buscas es mayor")

        }

        }

        println(s"Enhorabuena lo has logrado en $numIntentos intentos")        

    }

}