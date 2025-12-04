# JobSwipeApp

A Tinder-style job matching application built with Spring Boot and Vanilla JS.

## Prerequisites

- Java 17 or higher
- Maven 3.6+ (or use an IDE like IntelliJ IDEA/Eclipse)

## Project Structure

- `src/main/java`: Backend source code (Spring Boot)
- `src/main/resources/static`: Frontend source code (HTML/CSS/JS)
- `src/main/resources/application.properties`: Configuration file

## How to Run

### Using Command Line (Maven)

1.  **Navigate to the project directory:**
    ```bash
    cd JobSwipeApp
    ```

2.  **Run the application:**
    ```bash
    mvn spring-boot:run
    ```

3.  **Access the app:**
    Open [http://localhost:8080](http://localhost:8080) in your browser.

### Using an IDE (IntelliJ IDEA / Eclipse)

1.  Import the project as a **Maven Project**.
2.  Locate `src/main/java/com/example/jobswipe/JobSwipeApplication.java`.
3.  Right-click and select **Run 'JobSwipeApplication'**.

## Changing the Port

By default, the application runs on port **8080**.

### Option 1: Modify `application.properties`
Edit `src/main/resources/application.properties`:
```properties
server.port=9090
```

### Option 2: Command Line Argument
Run with a specific port without modifying the file:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments=--server.port=9090
```
