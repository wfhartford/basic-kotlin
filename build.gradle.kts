plugins {
  id("java")
  kotlin("jvm")
}

group = "ca.cutterslade"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

dependencies {
  implementation(kotlin("stdlib-jdk8"))
  implementation("io.github.oshai:kotlin-logging-jvm:7.0.3")
  implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.3.9")

  runtimeOnly("ch.qos.logback:logback-classic:1.5.18")

  testImplementation(platform("org.junit:junit-bom:5.10.0"))
  testImplementation("org.junit.jupiter:junit-jupiter")
  testImplementation("io.kotest:kotest-runner-junit5:6.0.2")
  testImplementation("io.kotest:kotest-assertions-core:6.0.2")
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
  useJUnitPlatform()
}
kotlin {
  jvmToolchain(21)
}
