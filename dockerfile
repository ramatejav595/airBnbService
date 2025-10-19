FROM eclipse-temurin:17
LABEL authors="ramateja"

WORKDIR app/

COPY target/airBnbApp-0.0.1-SNAPSHOT.jar /app/airBnbApp.jar

ENTRYPOINT ["java", "-jar", "airBnbApp.jar"]