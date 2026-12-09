# Day-8 Java Spring Boot Task Manager API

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
