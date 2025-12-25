# Используем официальный образ OpenJDK 17
FROM openjdk:17-jdk-slim

# Устанавливаем рабочую директорию внутри контейнера
WORKDIR /app

# Копируем jar-файл (укажи свой путь, если он отличается)
COPY target/*.jar mongo-db.jar

# Открываем порт для приложения
EXPOSE 8089

# Команда для запуска приложения
ENTRYPOINT ["java", "-jar", "mongo-db.jar"]