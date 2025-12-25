FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

EXPOSE 8093

COPY client-impl/target/*.jar client-impl.jar

ENTRYPOINT ["java", "-jar", "client-impl.jar"]