# -------- Build Stage --------
FROM maven:3.9.4-eclipse-temurin-21 AS build
WORKDIR /app

# Copy pom and source files
COPY . .

# Package the app (without running tests)
RUN mvn clean package -DskipTests

# -------- Runtime Stage --------
FROM eclipse-temurin:21-jdk-alpine
WORKDIR /app

# Copy the built JAR from the build stage
COPY --from=build /app/target/*.jar app.jar

# Run the application
CMD ["java", "-jar", "app.jar"]