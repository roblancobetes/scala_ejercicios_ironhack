error id: file:///C:/Users/robla/Desktop/prácticas_Big_Data/ejericios_scala/MapaInverso.scala:scala/collection/mutable/Map#
file:///C:/Users/robla/Desktop/prácticas_Big_Data/ejericios_scala/MapaInverso.scala
empty definition using pc, found symbol in pc: scala/collection/mutable/Map#
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -scala/collection/mutable/Map#
	 -MutableMap#
	 -scala/Predef.MutableMap#
offset: 519
uri: file:///C:/Users/robla/Desktop/prácticas_Big_Data/ejericios_scala/MapaInverso.scala
text:
```scala
import scala.collection.mutable.ArrayBuffer
import scala.collection.mutable.{Map=>MutableMap}

object MapaInverso {

    def main(args: Array[String]): Unit = {

        val edades = Map("Ana" -> 25, "Julio" -> 36,"Jose" -> 20)

        val inverso = crearInverso(edades)

        println(inverso.mkString("{",", ","}"))

        val inverso2 = edades.map((nombre,edad)=>(edad,nombre))

        println(inverso2.mkString("{",", ","}"))

    }

    def crearInverso(mapa: Map[String, Int]): MutableMap@@[Int,ArrayBuffer[String]] = {

        var inverso = MutableMap[Int,ArrayBuffer[String]]()

        for ((nombre,edad) <- mapa) {

            if (inverso.contains(edad)) inverso(edad).addOne(nombre)

            else inverso += (edad -> ArrayBuffer(nombre))

        }

        inverso

    }

}
```


#### Short summary: 

empty definition using pc, found symbol in pc: scala/collection/mutable/Map#