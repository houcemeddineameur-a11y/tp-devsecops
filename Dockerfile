# Image de base : Java 21 (JRE seulement = image plus légère et moins de vulnérabilités pour Trivy)
FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

# Copie le .jar produit par "mvn clean package"
COPY target/democyber-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
