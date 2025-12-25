FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

EXPOSE 8081

COPY user-impl/target/*.jar user-impl.jar

ENTRYPOINT ["java", "-jar", "user-impl.jar"]