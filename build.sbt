ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.7"

lazy val root = (project in file("."))
  .settings(
    name := "icm-client-init-stuck",
    idePackagePrefix := Some("com.azure.xiaofei")
  )

libraryDependencies ++= Seq(
  "com.azure" % "azure-core" % "1.57.0",
  "com.azure" % "azure-core-management" % "1.19.2",
  "com.azure" % "azure-json" % "1.5.0",
  "com.azure.resourcemanager" % "azure-resourcemanager" % "2.56.0",
  "com.azure.resourcemanager" % "azure-resourcemanager-test" % "2.0.0-beta.2" % Test,
  "org.mockito" % "mockito-core" % "4.11.0" % Test,
  "org.scalatest" %% "scalatest" % "3.2.19" % Test,
)
