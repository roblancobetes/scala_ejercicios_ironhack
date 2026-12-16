import scala.collection.mutable.ArrayBuffer
import scala.collection.mutable.{Map=>MutableMap}

object MapaInverso {

    def main(args: Array[String]): Unit = {

        val edades = Map("Ana" -> 25, "Julio" -> 36,"Jose" -> 20)

        val inverso = crearInverso(edades)

        println(inverso.mkString("{",", ","}"))

        val inverso2 = edades.map((nombre,edad)=>(edad,nombre))

        println(inverso2.mkString("{",", ","}"))

        val inverso3 = edades
                        .groupBy(_._2)
                        .view
                        .mapValues(_.keys.toList)
                        .toMap

        println(inverso3.mkString("{",", ","}"))
    }

    def crearInverso(mapa: Map[String, Int]): MutableMap[Int,ArrayBuffer[String]] = {

        var inverso = MutableMap[Int,ArrayBuffer[String]]()

        for ((nombre,edad) <- mapa) {

            if (inverso.contains(edad)) inverso(edad).addOne(nombre)

            else inverso += (edad -> ArrayBuffer(nombre))

        }

        inverso

    }

}