FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app
EXPOSE 8090
COPY notification-impl/target/notification-impl-*.jar notification-impl.jar
ENTRYPOINT ["java", "-jar", "notification-impl.jar"]