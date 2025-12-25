FROM openjdk:17-jdk-alpine

WORKDIR /app

EXPOSE 8761

COPY target/*.jar eureka-server.jar

ENTRYPOINT ["java", "-jar", "eureka-server.jar"]
