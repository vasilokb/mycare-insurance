FROM openjdk:17.0.1-jdk-slim

WORKDIR /app

EXPOSE 8080

COPY ./target/*.jar rbmqtest.jar

ENTRYPOINT ["java", "-jar", "rbmqtest.jar"]