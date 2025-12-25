pluginManagement {
    repositories {
        mavenLocal()
        gradlePluginPortal()  // Основной репозиторий для плагинов Gradle
        maven {
            url = uri("https://nexus.astondevs.ru/repository/MyCare-maven/")
            credentials {
                username = providers.gradleProperty("nexusUsername").getOrNull()
                password = providers.gradleProperty("nexusPassword").getOrNull()
            }
        }
    }
}

rootProject.name = "property-service"
include("property-db")
include("property-impl")
include("property-domain")
