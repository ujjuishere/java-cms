# Use an official OpenJDK runtime as a parent image
FROM eclipse-temurin:17-jre-alpine

WORKDIR /app

COPY target/cms-ehr-incentive-app-1.0-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]
