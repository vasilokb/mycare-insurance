plugins {
    id("org.springframework.boot") version "3.3.2"
    id("io.spring.dependency-management") version "1.1.6"
    id("org.jetbrains.kotlin.kapt")
    id("jacoco")
    id("org.sonarqube") version "4.4.1.3373"
    kotlin("jvm") version "1.9.24"
    kotlin("plugin.spring") version "1.9.24"
}

group = "ru.astondevs.mycare"
version = "1.0.0-SNAPSHOT"

var openApiVersion by extra("2.0.2")
var mapstructVersion by extra("1.5.5.Final")
var mapstructProcessorVersion by extra("1.5.5.Final")
var mockitoKotlinVersion by extra("5.4.0")
var springCloudVersion by extra("2023.0.1")

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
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
dependencyManagement {
    imports {
        mavenBom("org.springframework.cloud:spring-cloud-dependencies:$springCloudVersion")
    }
}
kapt {
    correctErrorTypes = true
    arguments {
        arg("mapstruct.defaultComponentModel", "spring")
    }
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.cloud:spring-cloud-starter-netflix-eureka-client")
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    implementation(project(":risks-db"))
    implementation(project(":risks-domain"))
    implementation(project(":risks-api"))
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:$openApiVersion")
    implementation("org.mapstruct:mapstruct:$mapstructVersion")
    annotationProcessor("org.mapstruct:mapstruct-processor:$mapstructProcessorVersion")
    kapt("org.mapstruct:mapstruct-processor:$mapstructProcessorVersion")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.mockito.kotlin:mockito-kotlin:$mockitoKotlinVersion")
    testImplementation("org.springframework.boot:spring-boot-testcontainers")
    testImplementation("org.testcontainers:junit-jupiter")
    testImplementation("org.testcontainers:testcontainers")
    testImplementation("org.testcontainers:postgresql")
    implementation("ru.astondevs.mycare:starter-exception-handler:1.0.0-SNAPSHOT")
    implementation("ru.astondevs.mycare:logging-spring-boot-starter:1.0.0-SNAPSHOT")
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}


// Добавляем конфигурацию для тестирования с использованием JUnit Platform
tasks.withType<Test> {
    useJUnitPlatform()
}

springBoot {
    mainClass.set("ru.astondevs.mycare.RisksImplApplicationKt")
}


jacoco {
    toolVersion = "0.8.11"
}

tasks.withType<Test> {
    configure<JacocoTaskExtension> {
        isIncludeNoLocationClasses = true
        excludes = listOf("jdk.internal.*")
    }
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
    reports {
        xml.required.set(true)
        html.required.set(true)
        html.outputLocation.set(layout.buildDirectory.dir("reports/jacoco/html"))
    }

    classDirectories.setFrom(
        files(classDirectories.files.map {
            fileTree(it) {
                exclude(
                    "**/mapper/**",
                    "**/dto/**",
                    "**/controller/**",
                    "**/config/**",
                    "**/util/**",
                    "**/*RisksImplApplication*"
                )
            }
        })
    )
}

tasks.jacocoTestCoverageVerification {
    dependsOn(tasks.jacocoTestReport)

    violationRules {
        rule {
            limit {
                minimum = BigDecimal.valueOf(0.05)
                counter = "INSTRUCTION"
                value = "COVEREDRATIO"
            }
            limit {
                minimum = BigDecimal.valueOf(0.05)
                counter = "LINE"
                value = "COVEREDRATIO"
            }
            limit {
                minimum = BigDecimal.valueOf(0.05)
                counter = "BRANCH"
                value = "COVEREDRATIO"
            }
            limit {
                minimum = BigDecimal.valueOf(0.05)
                counter = "METHOD"
                value = "COVEREDRATIO"
            }

            includes = listOf("ru.astondevs.mycare.service.*")
        }
    }
}

tasks.build {
    dependsOn(tasks.jacocoTestCoverageVerification)
}

sonar {
    properties {
        property("sonar.projectKey", "my-care-risk-sonar")
        property("sonar.projectName", project.name)
        property("sonar.host.url", System.getenv("SONAR_HOST_URL") ?: "")
        property("sonar.login", System.getenv("SONAR_LOGIN") ?: "")
        property(
            "sonar.coverage.jacoco.xmlReportPaths",
            "build/reports/jacoco/test/jacocoTestReport.xml"
        )
    }
}
