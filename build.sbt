ThisBuild / scalaVersion := "3.3.6"

name := "ejercicios_scala"

version := "0.1.0"

Compile / unmanagedSourceDirectories := Seq(baseDirectory.value)

Compile / unmanagedSources :=
  (baseDirectory.value * "*.scala").get

target := file("C:/Users/robla/Desktop/prácticas_Big_Data/ejericios_scala/target")