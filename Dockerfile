# 1. Define the base image with Java JDK/JRE
FROM eclipse-temurin:17-jre-jammy

WORKDIR /app

VOLUME /tmp

ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]