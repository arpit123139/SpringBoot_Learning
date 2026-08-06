FROM    maven:3-eclipse-temurin-22-alpine
#WORKDIR /app
#
#COPY ./target/SpringBoot-0.0.1-SNAPSHOT.jar .
#CMD ["java","-jar","SpringBoot-0.0.1-SNAPSHOT.jar"]

COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN chmod +x mvnw && ./mvnw dependency:go-offline

COPY src ./src

CMD ["./mvnw","spring-boot:run"]