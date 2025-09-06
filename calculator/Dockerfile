# Dockerfile Calculator
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app

# Copiar JAR já buildado localmente
COPY target/calculator-1.0.0.jar app.jar

EXPOSE 8081
ENTRYPOINT ["java", "-jar", "app.jar"]
