import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    id("org.springframework.boot") version "3.3.2"
    kotlin("jvm") version "1.9.24"
}

group = "ru.astondevs.mycare"
version = "1.0.0-SNAPSHOT"

val liquibaseVersion by extra {"4.29.0"}
val postgresqlVersion by extra {"42.7.2"}

repositories {
    mavenLocal()
    mavenCentral()
    maven {
        url = uri("https://nexus.astondevs.ru/repository/MyCare-maven/")
        isAllowInsecureProtocol = true
        credentials {
            username = findProperty("nexusUsername") as String? ?: ""
            password = findProperty("nexusPassword") as String? ?: ""
        }
    }
}


dependencies {
    implementation("org.liquibase:liquibase-core:$liquibaseVersion")
    implementation("org.postgresql:postgresql:$postgresqlVersion")
    testImplementation("org.jetbrains.kotlin:kotlin-test")
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(17)
}
tasks.withType<BootJar> {
    enabled = false
}
