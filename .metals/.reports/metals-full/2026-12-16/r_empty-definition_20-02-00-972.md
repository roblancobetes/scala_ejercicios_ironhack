error id: file:///C:/Users/robla/Desktop/prácticas_Big_Data/ejericios_scala/build.sbt:
file:///C:/Users/robla/Desktop/prácticas_Big_Data/ejericios_scala/build.sbt
empty definition using pc, found symbol in pc: 
empty definition using semanticdb
empty definition using fallback
non-local guesses:
	 -target.
	 -target#
	 -target().
	 -scala/Predef.target.
	 -scala/Predef.target#
	 -scala/Predef.target().
offset: 238
uri: file:///C:/Users/robla/Desktop/prácticas_Big_Data/ejericios_scala/build.sbt
text:
```scala
ThisBuild / scalaVersion := "3.3.6"

name := "ejercicios_scala"

version := "0.1.0"

Compile / unmanagedSourceDirectories := Seq(baseDirectory.value)

Compile / unmanagedSources :=
  (baseDirectory.value * "*.scala").get

targe@@t := "<WORKSPACE>"
```


#### Short summary: 

empty definition using pc, found symbol in pc: 