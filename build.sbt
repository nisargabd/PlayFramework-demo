name := "course-play"

version := "1.0"

lazy val root = (project in file(".")).enablePlugins(PlayJava)

scalaVersion := "2.13.16"

libraryDependencies ++= Seq(
  guice,
  "org.postgresql" % "postgresql" % "42.7.2",

  // Jakarta Persistence + Hibernate 6
  "jakarta.persistence" % "jakarta.persistence-api" % "3.1.0",
  "org.hibernate.orm" % "hibernate-core" % "6.4.4.Final",

  // Jakarta Validation
  "javax.validation" % "validation-api" % "2.0.1.Final",
  "org.hibernate.validator" % "hibernate-validator" % "6.2.5.Final"

)
