FROM maven:3-eclipse-temurin-22-alpine

WORKDIR /app

COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw dependency:go-offline

COPY  src ./src
CMD ["./mvnw","spring-boot:run"]