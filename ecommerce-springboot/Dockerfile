FROM openjdk:11-jre-slim

# Set the working directory
WORKDIR /app

# Copy the Maven build artifact
COPY target/ecommerce-springboot-0.0.1-SNAPSHOT.jar ecommerce-springboot.jar

# Expose the application port
EXPOSE 8080

# Define the entry point for the application
ENTRYPOINT ["java", "-jar", "ecommerce-springboot.jar"]