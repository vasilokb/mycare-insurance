FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

EXPOSE 8092

COPY employee-impl/target/*.jar employee-impl.jar

ENTRYPOINT ["java", "-jar", "employee-impl.jar"]