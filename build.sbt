lazy val scala3 = project
  .in(file("scala3"))
  .settings(
    name := "scala3",
    scalaVersion := "3.7.3",
  )

lazy val scala2 = project
  .in(file("scala2"))
  .dependsOn(scala3)
  .settings(
    name := "scala2",
    scalaVersion := "2.13.16",
    scalacOptions += "-Ytasty-reader",
  )

lazy val root = project
  .in(file("."))
  .aggregate(scala2, scala3)
  .settings(
    name := "scala-cannot-override-bug-reproduction"
  )
