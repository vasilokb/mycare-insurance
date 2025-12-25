FROM eclipse-temurin:17-jdk-alpine

LABEL authors="Valery Remizov"

WORKDIR /app

EXPOSE 8087

COPY promo-impl/target/promo-impl-*.jar promo-impl.jar

ENTRYPOINT ["java", "-jar", "promo-impl.jar"]