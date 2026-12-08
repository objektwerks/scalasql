enablePlugins(JmhPlugin)

name := "scalasql"
organization := "objektwerks"
version := "5.0.0"
scalaVersion := "3.10.2-RC1"
libraryDependencies ++= {
  Seq(
    "com.lihaoyi" %% "scalasql-namedtuples" % "0.3.2",
    "com.h2database" % "h2" % "2.4.240",
    "com.typesafe" % "config" % "1.4.3",
    "ch.qos.logback" % "logback-classic" % "1.6.6",
    "org.scalatest" %% "scalatest" % "3.2.19" % Test
  )
}
scalacOptions ++= Seq(
  "-Wunused:all"
)
