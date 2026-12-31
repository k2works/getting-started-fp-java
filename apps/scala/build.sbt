scalaVersion := "3.9.0"

lazy val root = (project in file("."))
  .settings(
    name := "fp-java-scala",
    scalacOptions ++= Seq("-deprecation", "-feature", "-Werror"),
    libraryDependencies += "org.scalatest" %% "scalatest" % "3.2.20" % Test
  )
