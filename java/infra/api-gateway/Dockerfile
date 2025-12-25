FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

EXPOSE 9000

COPY target/*.jar api-gateway.jar

ENTRYPOINT ["java", "-jar", "api-gateway.jar"]