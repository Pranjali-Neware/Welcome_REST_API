# Use Java 21 (recommended tor Spring Boot 3)
FROM eclipse-temurin:21-jdk-alpine

# Set working directory
WORKDIR /app

# Copy jar file
COPY target/*.jar app.jar

#Expose port (Render needs this)
EXPOSE 8080

# Run jar
ENTRYPOINT ["java","-jar","/app/app.jar"]