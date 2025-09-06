# ---------- ETAPA DE BUILD ----------
FROM maven:3.9.6-eclipse-temurin-17 AS build

WORKDIR /app

# Copia todos os ficheiros do projeto (incluindo pom.xml pai)
COPY . .

# Build de todos os módulos
RUN mvn clean package -DskipTests

# ---------- ETAPA DE RUNTIME REST ----------
FROM eclipse-temurin:17-jre-jammy AS rest-runtime

WORKDIR /app
COPY --from=build /app/rest/target/rest-1.0.0.jar app-rest.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app-rest.jar"]

# ---------- ETAPA DE RUNTIME CALCULATOR (opcional) ----------
FROM eclipse-temurin:17-jre-jammy AS calculator-runtime

WORKDIR /app
COPY --from=build /app/calculator/target/calculator-1.0.0.jar app-calculator.jar
ENTRYPOINT ["java", "-jar", "app-calculator.jar"]
