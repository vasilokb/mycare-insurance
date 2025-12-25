pluginManagement {
    repositories {
        credentials {
            username = providers.gradleProperty("nexusUsername").getOrNull()
            password = providers.gradleProperty("nexusPassword").getOrNull()
        }
        maven {
            url "https://nexus.astondevs.ru/repository/MyCare-maven/"
            isAllowInsecureProtocol true
        }
    }
}
rootProject.name = "risks-domain"





