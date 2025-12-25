FROM gradle:8-jdk17

WORKDIR /app

EXPOSE 8088

COPY risks-impl/build/libs/risks-impl-1.0.0-SNAPSHOT.jar risks-impl.jar

ENTRYPOINT ["java", "-jar", "risks-impl.jar"]