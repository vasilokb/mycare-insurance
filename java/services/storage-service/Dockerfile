FROM eclipse-temurin:17-jdk-alpine

WORKDIR /app

EXPOSE 9002

COPY storage-impl/target/*.jar storage-impl.jar

ENTRYPOINT ["java", "-jar", "storage-impl.jar"]