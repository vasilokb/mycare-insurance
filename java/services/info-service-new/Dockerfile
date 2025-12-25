FROM eclipse-temurin:17-jdk-alpine

LABEL authors="Valery Remizov"

WORKDIR /app

EXPOSE 8087

COPY info-impl/target/info-impl-*.jar info-impl.jar

ENTRYPOINT ["java", "-jar", "info-impl.jar"]