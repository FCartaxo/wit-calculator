# Dockerfile REST
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

# Copiar JAR já buildado localmente
COPY target/rest-1.0.0.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
