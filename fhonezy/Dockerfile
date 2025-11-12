# ✅ Use official OpenJDK 21 (Temurin) image
FROM eclipse-temurin:21-jdk

# Set working directory
WORKDIR /app

# Copy built JAR file from Maven/Gradle target folder
COPY target/fhonezy-0.0.1-SNAPSHOT.jar app.jar

# Expose Spring Boot default port
EXPOSE 8080

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]
