# --- Étape 1 : Compilation et packaging avec Maven + JDK 21 ---
FROM eclipse-temurin:21-jdk-jammy AS build
ARG SERVICE_MODULE
WORKDIR /workspace

# Copie du cache / fichiers Maven en premier pour optimiser les couches
COPY .mvn/ .mvn/
COPY mvnw pom.xml ./
COPY ${SERVICE_MODULE}/pom.xml ./${SERVICE_MODULE}/pom.xml

# Téléchargement des dépendances du module ciblé
RUN chmod +x mvnw && ./mvnw -pl ${SERVICE_MODULE} -am dependency:go-offline -B

# Copie des sources du module et compilation
COPY ${SERVICE_MODULE}/src ./${SERVICE_MODULE}/src
RUN ./mvnw -pl ${SERVICE_MODULE} -am clean package -DskipTests -B

# --- Étape 2 : Image d'exécution légère (JRE 21) ---
FROM eclipse-temurin:21-jre-jammy AS runtime
ARG SERVICE_MODULE
WORKDIR /app

# Utilisateur non-root pour la sécurité
RUN addgroup --system spring && adduser --system spring --ingroup spring
USER spring:spring

COPY --from=build /workspace/${SERVICE_MODULE}/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-jar", "app.jar"]