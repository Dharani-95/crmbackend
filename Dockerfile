# Build stage
FROM maven:3.8.3-openjdk-17 AS build
WORKDIR /app
COPY . /app/
RUN mvn clean package -DskipTests

# Production stage (Ubuntu-based)
FROM openjdk:17-slim
WORKDIR /app

# Copy built JAR from build stage
COPY --from=build /app/target/*.jar /app/app.jar

# Expose port
EXPOSE 8080

# Run the application
# Set Java Heap Memory Options
ENV JAVA_OPTS="-Xms1g -Xmx4g -XX:+UseG1GC"

# Run the application with updated memory settings
ENTRYPOINT exec java $JAVA_OPTS -jar app.jar --spring.profiles.active=prd
