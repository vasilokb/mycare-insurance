import org.springframework.boot.gradle.tasks.bundling.BootJar

plugins {
    id("org.springframework.boot") version "3.3.2"
    kotlin("jvm") version "1.9.24"
    kotlin("plugin.spring") version "1.9.24"
    id("io.spring.dependency-management") version "1.1.6"
}

group = "ru.astondevs.mycare"
version = "1.0.0-SNAPSHOT"

var openApiVersion by extra("2.3.0")

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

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
    implementation("org.springframework.boot:spring-boot-starter-validation:3.3.2")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:$openApiVersion")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation(project(":risks-domain"))

}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
tasks.withType<BootJar> {
    enabled = false
}
