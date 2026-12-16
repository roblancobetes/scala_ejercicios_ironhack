import scala.util.Random
import scala.io.StdIn.readInt

object JuegoDeclarativo {

    def main(args: Array[String]):Unit = {

        val numeroSecreto:Int = Random.between(0,101) // Elegimos un entero entre 0 y 100

        jugar(numeroSecreto, 1)

    }

    def jugar(numeroSecreto: Int, contador: Int):Unit = {

        println("Introduce un número entre 0 y 100: ")

        val intento = readInt()

        if (intento == numeroSecreto) println(s"Enhorabuena lo has logrado en $contador intentos")

        else {

        if (numeroSecreto < intento) println("El número que buscas es menor")

        else println("El número que buscas es mayor")

        jugar(numeroSecreto,contador + 1)

        }

    }

}