FROM maven:3.9.6-eclipse-temurin-21-alpine
WORKDIR /serve
EXPOSE 45000
COPY . /serve
CMD ["mvn", "allure:serve", "-Dallure.serve.port=45000"]
