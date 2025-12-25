FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

EXPOSE 8085

COPY property-impl/target/*.jar property-impl.jar

ENTRYPOINT ["java", "-jar", "property-impl.jar"]