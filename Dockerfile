# --- Étape 1 : Compilation et packaging avec Maven + JDK 21 ---
FROM eclipse-temurin:21-jdk-jammy AS build
ARG SERVICE_MODULE
WORKDIR /workspace

RUN apt-get update && apt-get install -y --no-install-recommends maven && rm -rf /var/lib/apt/lists/*

# Copie des fichiers POM en premier pour optimiser le cache
COPY pom.xml ./
COPY ${SERVICE_MODULE}/pom.xml ./${SERVICE_MODULE}/pom.xml

# Pré-téléchargement des dépendances (ne bloque pas si un goal offline échoue)
RUN mvn -f ${SERVICE_MODULE}/pom.xml dependency:go-offline -B || true

# Copie des sources du module et compilation
COPY ${SERVICE_MODULE}/src ./${SERVICE_MODULE}/src
RUN mvn -f ${SERVICE_MODULE}/pom.xml clean package -DskipTests -B

# --- Étape 2 : Image d'exécution légère (JRE 21) ---
FROM eclipse-temurin:21-jre-jammy AS runtime
ARG SERVICE_MODULE
WORKDIR /app

RUN addgroup --system spring && adduser --system spring --ingroup spring
USER spring:spring

COPY --from=build /workspace/${SERVICE_MODULE}/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]