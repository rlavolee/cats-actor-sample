// build.sbt
import org.portablescala.sbtplatformdeps.PlatformDepsPlugin.autoImport._
import scala.scalanative.build._

ThisBuild / version      := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "2.13.18"

val commonDeps = Def.setting(Seq(
  "co.fs2"         %%% "fs2-core"    % "3.13.0",
  "org.typelevel"  %%% "cats-effect" % "3.7.0",
  "org.typelevel"  %%% "cats-core"   % "2.13.0",
  "com.suprnation" %%% "cats-actors" % "2.1.0"
))

val commonSettings = Def.settings(
  libraryDependencies ++= commonDeps.value
)

val jsSettings = Def.settings(
  scalaJSUseMainModuleInitializer := true
)

val nativeSettings = Def.settings(
  nativeConfig ~= {
    _.withLTO(LTO.none)
      .withMode(Mode.releaseFast)
      .withGC(GC.immix)
  }
)

lazy val sample1 = crossProject(JVMPlatform, JSPlatform, NativePlatform)
  .crossType(CrossType.Pure).in(file("sample1"))
  .settings(commonSettings, name := "sample1", Compile / mainClass := Some("com.suprnation.JungleChaos"))
  .jsSettings(jsSettings).nativeSettings(nativeSettings)

lazy val sample2 = crossProject(JVMPlatform, JSPlatform, NativePlatform)
  .crossType(CrossType.Pure).in(file("sample2"))
  .settings(commonSettings, name := "sample2", Compile / mainClass := Some("com.suprnation.CatCafeFSM"))
  .jsSettings(jsSettings).nativeSettings(nativeSettings)

lazy val sample3 = crossProject(JVMPlatform, JSPlatform, NativePlatform)
  .crossType(CrossType.Pure).in(file("sample3"))
  .settings(commonSettings, name := "sample3", Compile / mainClass := Some("com.suprnation.CatCircus"))
  .jsSettings(jsSettings).nativeSettings(nativeSettings)

lazy val sample4 = crossProject(JVMPlatform, JSPlatform, NativePlatform)
  .crossType(CrossType.Pure).in(file("sample4"))
  .settings(commonSettings, name := "sample4", Compile / mainClass := Some("com.suprnation.samples.logic.LogicCircuitSimulator"))
  .jsSettings(jsSettings).nativeSettings(nativeSettings)

lazy val sample5 = crossProject(JVMPlatform, JSPlatform, NativePlatform)
  .crossType(CrossType.Pure).in(file("sample5"))
  .settings(commonSettings, name := "sample5", Compile / mainClass := Some("com.suprnation.samples.Main"))
  .jsSettings(jsSettings).nativeSettings(nativeSettings)

lazy val sample6 = crossProject(JVMPlatform, JSPlatform, NativePlatform)
  .crossType(CrossType.Pure).in(file("sample6"))
  .settings(commonSettings, name := "sample6", Compile / mainClass := Some("com.suprnation.Sample6"))
  .jsSettings(jsSettings).nativeSettings(nativeSettings)

lazy val root = project
  .in(file("."))
  .aggregate(
    sample1.jvm, sample1.js, sample1.native,
    sample2.jvm, sample2.js, sample2.native,
    sample3.jvm, sample3.js, sample3.native,
    sample4.jvm, sample4.js, sample4.native,
    sample5.jvm, sample5.js, sample5.native,
    sample6.jvm, sample6.js, sample6.native
  )
  .settings(
    publish / skip    := true,
    Compile / sources := Seq.empty,
    Test    / sources := Seq.empty
  )
