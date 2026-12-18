import sbt._
import play.sbt.PlayImport._
import play.core.PlayVersion

private object AppDependencies {

  private val playVersion = "play-30"
  private val bootstrapVersion = "10.10.0"

  val compile: Seq[ModuleID] = Seq(
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-$playVersion"        %  "2.11.0",
    "uk.gov.hmrc"       %% s"bootstrap-backend-$playVersion" % bootstrapVersion,
    "uk.gov.hmrc"       %% s"domain-$playVersion"            % "13.0.0",
    "uk.gov.hmrc.mongo" %% s"hmrc-mongo-$playVersion"        %  "2.15.0",
    "uk.gov.hmrc"       %% s"bootstrap-backend-$playVersion" % bootstrapVersion exclude("org.apache.commons", "commons-lang3"),
    ws
  )

  val test: Seq[ModuleID] = Seq(
    "uk.gov.hmrc"         %% s"bootstrap-test-$playVersion" % bootstrapVersion,
    "org.scalacheck"      %% "scalacheck"                   % "1.18.1",
    "org.scalatestplus"   %% "mockito-3-4"                  % "3.2.10.0"
  ).map(_ % "test")

  def apply(): Seq[ModuleID] = compile ++ test
}
