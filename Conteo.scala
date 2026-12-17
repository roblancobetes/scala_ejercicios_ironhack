@main def Conteo(): Unit = {

val lista =List(" Scala ", "spark", "", " FUNCIONAL ", "scala", "Spark")

val conteoPalabras = lista
            .map(_.trim.toLowerCase)
            .filter(! _.isEmpty)
            .groupMapReduce(identity)(_=>1)(_+_)

println(conteoPalabras.mkString("{",", ","}"))

val conteoLetras = lista
            .map(_.trim.toLowerCase)
            .filter(! _.isEmpty)
            .foldLeft(0)((acc,palabra)=>acc+palabra.length)

println(conteoLetras)

}