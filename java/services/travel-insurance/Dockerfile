FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

EXPOSE 8086

COPY travel-impl/target/*.jar travel-impl.jar

ENTRYPOINT ["java", "-jar", "travel-impl.jar"]