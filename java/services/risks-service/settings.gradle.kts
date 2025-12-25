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

rootProject.name = "risks-service"
include("risks-db")
include("risks-impl")
include("risks-domain")
include("risks-api")
