FROM maven:3.9.10-sapmachine-21 AS build

WORKDIR /app

COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src
RUN mvn clean package -DskipTests

FROM openjdk:21-jdk

WORKDIR /app

COPY --from=build /app/target/E-Commerce-backend-0.0.1-SNAPSHOT.jar .

EXPOSE 5454

ENTRYPOINT ["java","-jar","/app/E-Commerce-backend-0.0.1-SNAPSHOT.jar"]


