FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

EXPOSE 8087

COPY auto-impl/target/*.jar auto-impl.jar

ENTRYPOINT ["java", "-jar", "auto-impl.jar"]