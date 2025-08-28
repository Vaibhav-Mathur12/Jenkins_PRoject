# E-commerce Spring Boot Application

This is a complete E-commerce application built using Spring Boot, Maven, and Docker. It includes a modular structure with controllers, services, repositories, and models for managing products, users, and orders. The application is integrated with Jenkins for CI/CD and SonarQube for code quality analysis.

## Table of Contents
1. [Prerequisites](#prerequisites)
2. [Setup Instructions](#setup-instructions)
3. [PostgreSQL Configuration](#postgresql-configuration)
4. [SonarQube Configuration](#sonarqube-configuration)
5. [Jenkins Configuration](#jenkins-configuration)
6. [Running the Application](#running-the-application)
7. [VS Code Setup](#vs-code-setup)
8. [Connecting to SonarQube and PostgreSQL](#connecting-to-sonarqube-and-postgresql)

## Prerequisites
Before you begin, ensure you have the following tools installed:
- Java (JDK 11 or higher)
- Maven
- Docker
- Jenkins
- Git
- PostgreSQL
- SonarQube
- Visual Studio Code

## Setup Instructions
1. Clone the repository:
   ```
   git clone <repository-url>
   cd ecommerce-springboot
   ```

2. Build the project using Maven:
   ```
   mvn clean install
   ```

## PostgreSQL Configuration
1. Install PostgreSQL on a remote Ubuntu VM.
2. Create a database for SonarQube:
   ```sql
   CREATE DATABASE sonarqube;
   CREATE USER sonar WITH ENCRYPTED PASSWORD 'your_password';
   GRANT ALL PRIVILEGES ON DATABASE sonarqube TO sonar;
   ```

3. Update the `application.properties` file with the PostgreSQL connection settings.

## SonarQube Configuration
1. Install SonarQube on your server.
2. Configure SonarQube to use the PostgreSQL database created earlier.
3. Start SonarQube and ensure it is running.

## Jenkins Configuration
1. Install Jenkins and set it up to integrate with GitHub.
2. Create a new pipeline job and point it to the repository.
3. Use the provided `Jenkinsfile` for the CI/CD pipeline configuration.

## Running the Application
You can run the application using Maven:
```
mvn spring-boot:run
```
Or build and run it using Docker:
1. Build the Docker image:
   ```
   docker build -t ecommerce-springboot .
   ```

2. Run the Docker container:
   ```
   docker run -p 8080:8080 ecommerce-springboot
   ```

## VS Code Setup
1. Open the project in Visual Studio Code using the provided `.code-workspace` file.
2. Install recommended extensions for Java, Spring Boot, Docker, and SonarLint.

## Connecting to SonarQube and PostgreSQL
1. Ensure the application is configured to connect to the SonarQube server.
2. Update the connection settings in the `application.properties` file to point to the PostgreSQL database.

## Conclusion
This README provides a comprehensive guide to setting up and running the E-commerce Spring Boot application. Follow the instructions carefully to ensure a smooth setup process.