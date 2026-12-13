# Day-8 Java Spring Boot Task Manager API

[![Java CI](https://github.com/ritu-4444/Java-SpringBoot-Task-Manager-API/actions/workflows/maven.yml/badge.svg)](https://github.com/ritu-4444/Java-SpringBoot-Task-Manager-API/actions/workflows/maven.yml)

## Project Overview
This project is a simple REST API-based Task Manager developed using Java and Spring Boot. It allows users to create, view, update, and delete tasks using HTTP requests.

## Technologies Used
- Java 21
- Spring Boot
- Maven
- REST API
- JSON

## Features
- Create a new task.
- View all tasks.
- View a task by its ID.
- Update an existing task.
- Delete a task.
- Automatically assign unique IDs to tasks.
- Set the default task status to `TODO`.

## API Endpoints

| HTTP Method | Endpoint | Description |
|---|---|---|
| GET | `/api/hello` | Test the API |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve a task by ID |
| POST | `/api/tasks` | Create a new task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Sample JSON Request

```json
{
  "title": "Complete Java project",
  "status": "TODO"
}
```

## How to Run the Project

1. Clone this repository.
2. Open the project folder in VS Code.
3. Run the following command in the terminal:

```bash
./mvnw spring-boot:run
```

For Windows, use:

```powershell
.\mvnw.cmd spring-boot:run
```

4. The application runs at:

`http://localhost:8080`

## Learning Outcomes
- Understanding REST API development.
- Working with Spring Boot controllers.
- Implementing GET, POST, PUT, and DELETE operations.
- Handling JSON requests and responses.
- Testing API endpoints.



---

# Day 9: Task Manager REST API with Spring Data JPA

## Project Overview

Upgraded the Day 8 Task Manager REST API by replacing in-memory storage with database storage using Spring Data JPA and H2 Database.

The application allows users to create, view, update and delete tasks while storing task information permanently.

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- H2 Database
- Maven

## Architecture

- **Task Entity:** Represents task details in the database.
- **TaskRepository:** Performs database operations using JpaRepository.
- **TaskService:** Handles business logic.
- **TaskController:** Handles HTTP requests and responses.
- **ApiExceptionHandler:** Handles validation and application errors.

## Features Implemented

- Create new tasks.
- Retrieve all tasks.
- Retrieve tasks by ID.
- Update existing tasks.
- Delete tasks.
- Store task data using H2 Database.
- Validate task titles using `@NotBlank`.
- Handle invalid requests with HTTP 400.
- Handle missing tasks with HTTP 404.
- Preserve data after application restart.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks` | Get all tasks |
| GET | `/api/tasks/{id}` | Get task by ID |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Database Configuration

- Database: H2
- Storage: File-based database
- H2 Console: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:file:./data/tasksdb`

## Testing and Verification

- Tested all CRUD operations.
- Verified input validation.
- Tested 400 Bad Request and 404 Not Found responses.
- Restarted the application and verified that saved tasks remained available.
- Checked database records using the H2 Console.

## Day 9 Outcome

Successfully integrated Spring Data JPA and H2 Database into the Task Manager REST API with persistent storage, layered architecture, validation and error handling.



## Day 10 – Testing & CI/CD

### Overview
Improved the Task Manager REST API by adding automated tests and setting up a GitHub Actions CI workflow.

### Technologies Used
- Java 21
- Spring Boot
- JUnit 5
- Mockito
- MockMvc
- Maven
- GitHub Actions

### Testing
Implemented automated tests to verify the application's functionality.

- **TaskServiceTest:** Tests service-layer operations using JUnit 5 and Mockito.
- **TaskControllerTest:** Tests REST API endpoints using MockMvc.
- Verified API responses and HTTP status codes.
- Tested CRUD operations.

### Test Results
- Total tests: 10
- Failures: 0
- Errors: 0
- Skipped: 0
- Build Status: SUCCESS

### Continuous Integration (CI)
Configured GitHub Actions to automatically build and test the project.

- Added a Maven workflow in `.github/workflows/maven.yml`.
- Automated testing through GitHub Actions.
- Verified successful workflow execution.

### Outcome
Successfully implemented automated testing and CI using GitHub Actions, improving the reliability and maintainability of the Task Manager API.



## Day 11 – Docker and Containerization

### Overview
Worked on containerizing the Java Spring Boot Task Manager API using Docker. Created a multi-stage Dockerfile to package the application into a Docker image.

### Technologies Used
- Java 21
- Spring Boot
- Maven
- Docker
- Eclipse Temurin

### Work Completed
- Created a `Dockerfile` in the project root.
- Used a Maven build stage to package the Spring Boot application.
- Used Eclipse Temurin 21 JRE for the runtime stage.
- Configured the application to expose port `8080`.
- Configured the container to run the application using the Java JAR file.

### Dockerfile
```dockerfile
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B -DskipTests package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/taskmanager-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

### Build Verification
Attempted to build the Docker image using:

```bash
docker build -t taskmanager-app .
```

The build was blocked by a Maven Central connection reset while downloading dependencies. The Dockerfile was created and added to the repository.

### Key Learnings
- Understood the basics of Docker and containerization.
- Learned how multi-stage Docker builds work.
- Understood the difference between build-time and runtime environments.
- Learned how Dockerfiles define application images and container startup commands.
