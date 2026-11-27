# Book Exchange

## Prerequisites

- Java (JDK 25+)
- Maven (or the Maven wrapper `./mvnw`)
- Docker & Docker Compose

## How to Run

1. **Start the PostgreSQL database:**
   ```bash
   docker compose up -d
   ```

2. **Run the Spring Boot app:**
   ```bash
   ./mvnw spring-boot:run
   ```
   *(Or `mvn spring-boot:run` if using a local Maven installation.)*

3. **Open the app in your browser:**
   ```
   http://localhost:8080
   ```

## Stopping the App

- Press `Ctrl + C` in the terminal running the app.
- Stop the database container:
  ```bash
  docker compose down
  ```
