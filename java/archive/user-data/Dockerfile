FROM openjdk:23-ea-slim-bullseye
COPY target/ .
# COPY target/user-db/* /user-db/
ENTRYPOINT ["java","-jar","user-impl-1.0.0-SNAPSHOT.jar"]