import sbt._

object Dependencies {
  private val awsSdkVersion = "2.57.13"
  private val byteBuddyVersion = "1.18.17"
  private val circeVersion = "0.14.17"
  private lazy val nettyVersion = "4.2.21.Final"
  private lazy val scalaTestVersion = "3.2.20"

  lazy val awsCrt = "software.amazon.awssdk.crt" % "aws-crt" % "0.50.2"
  lazy val byteBuddy = "net.bytebuddy" % "byte-buddy" % byteBuddyVersion
  lazy val byteBuddyAgent = "net.bytebuddy" % "byte-buddy-agent" % byteBuddyVersion
  lazy val catsCore = "org.typelevel" %% "cats-core" % "2.13.0"
  lazy val catsEffect = "org.typelevel" %% "cats-effect" % "3.7.1"
  lazy val circeGeneric = "io.circe" %% "circe-generic" % circeVersion
  lazy val circeParser = "io.circe" %% "circe-parser" % circeVersion
  lazy val circe = "io.circe" %% "circe-core" % circeVersion
  lazy val dynamoDB = "software.amazon.awssdk" % "dynamodb" % awsSdkVersion
  lazy val eventBridgeSdk = "software.amazon.awssdk" % "eventbridge" % awsSdkVersion
  lazy val mockito = "org.scalatestplus" %% "mockito-5-12" % "3.2.19.0"
  lazy val nettyBuffer = "io.netty" % "netty-buffer" % nettyVersion
  lazy val nettyCodecHttp2 = "io.netty" % "netty-codec-http2" % nettyVersion
  lazy val nettyCodecHttp = "io.netty" % "netty-codec-http" % nettyVersion
  lazy val nettyCodec = "io.netty" % "netty-codec" % nettyVersion
  lazy val nettyCommon = "io.netty" % "netty-common" % nettyVersion
  lazy val nettyHandler = "io.netty" % "netty-handler" % nettyVersion
  lazy val nettyResolver = "io.netty" % "netty-resolver" % nettyVersion
  lazy val nettyTransportClasses = "io.netty" % "netty-transport-classes-epoll" % nettyVersion
  lazy val nettyTransport = "io.netty" % "netty-transport" % nettyVersion
  lazy val reactorTest = "io.projectreactor" % "reactor-test" % "3.8.10"
  lazy val s3Sdk = "software.amazon.awssdk" % "s3" % awsSdkVersion
  lazy val stsSdk = "software.amazon.awssdk" % "sts" % awsSdkVersion
  lazy val scalaTest = "org.scalatest" %% "scalatest" % scalaTestVersion
  lazy val scanamo = "org.scanamo" %% "scanamo" % "7.0.0"
  lazy val snsSdk = "software.amazon.awssdk" % "sns" % awsSdkVersion
  lazy val sfnSdk = "software.amazon.awssdk" % "sfn" % awsSdkVersion
  lazy val sqsSdk = "software.amazon.awssdk" % "sqs" % awsSdkVersion
  lazy val ssmSdk = "software.amazon.awssdk" % "ssm" % awsSdkVersion
  lazy val secretsManagerSdk = "software.amazon.awssdk" % "secretsmanager" % awsSdkVersion
  lazy val transferManager = "software.amazon.awssdk" % "s3-transfer-manager" % awsSdkVersion
}
