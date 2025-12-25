FROM eclipse-temurin:17-jdk-alpine

LABEL authors="Ruslan Radevich"

WORKDIR /app

EXPOSE 8094

COPY aviation-impl/target/*.jar aviation-impl.jar

ENTRYPOINT ["java", "-jar", "aviation-impl.jar"]
