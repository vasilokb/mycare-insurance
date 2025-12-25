plugins {
    id("org.springframework.boot") version "3.3.2"
    id("io.spring.dependency-management") version "1.1.6"
    kotlin("jvm") version "1.9.24"
    kotlin("plugin.spring") version "1.9.24"
    `maven-publish`
    `java-library`
}

group = "ru.astondevs.mycare"
version = "1.0.0-SNAPSHOT"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(17)
    }
}

repositories {
    mavenCentral()
    mavenLocal()
}

publishing {
    publications {
        create<MavenPublication>("property-service") {
            from(components["java"])
        }
    }
}

subprojects {
    apply(plugin = "maven-publish")
    apply(plugin = "java-library")

    publishing {
        publications {
            create<MavenPublication>("mavenJava") {
                from(components["java"])
            }
        }
    }
}

tasks.register("publishModulesInOrder") {
    dependsOn(":property-db:publishToMavenLocal")
    dependsOn(":property-domain:publishToMavenLocal")
    dependsOn(":property-impl:publishToMavenLocal")
}

tasks.named("publish") {
    dependsOn("publishModulesInOrder")
    finalizedBy(":property-impl:compileKotlin")
    finalizedBy(":property-impl:publishToMavenLocal")
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
