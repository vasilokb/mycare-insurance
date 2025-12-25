FROM openjdk:23-ea-slim-bullseye
COPY target/*.jar app.jar
COPY target/classes/environment.yml environment.yml
ENTRYPOINT ["java","-jar","app.jar"]