# Student Management System

A full-stack web application for managing student records. The project provides a React-based user interface and a Spring Boot REST API connected to a MySQL database.

## Tech Stack

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Maven
- MySQL

### Frontend
- React
- Vite
- JavaScript
- Axios
- CSS

## Features

- **Student CRUD:** Create, view, update, and delete student records.
- **Search:** Find students by name.
- **Filtering:** Filter student records using gender, city, age, and date of birth.
- **Sorting:** Sort student data where supported by the selected listing/filter.
- **Pagination:** Retrieve student records page by page.
- **Input validation:** Validate student details before saving.
- **DTO-based data transfer:** Use Data Transfer Objects to keep API request/response data separate from persistence entities.
- **Address details:** Store student address information separately within the student data.

## Project Structure

The frontend and backend are maintained in separate directories.

```text
student-management-system/
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       └── resources/
│   ├── pom.xml
│   └── mvnw
│
├── frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── vite.config.js
│
└── README.md
```

> The directory names above illustrate the expected layout. Adjust them if your local repository uses a different backend folder name.

## Requirements

Install the following before running the project:

- Java JDK (a version supported by the backend's Spring Boot configuration)
- Maven, or use the included Maven Wrapper
- Node.js and npm
- MySQL Server

## Getting Started

### 1. Clone the repository

```bash
git clone <your-repository-url>
cd <repository-folder>
```

### 2. Configure the MySQL database

Create a database in MySQL:

```sql
CREATE DATABASE student_management;
```

Configure the database connection in the backend's `src/main/resources/application.properties` file. For example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/student_management
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Use your own MySQL username and password. Keep credentials out of public repositories; use environment variables or an untracked local configuration for real deployments.

### 3. Run the backend

Open a terminal in the backend directory:

```bash
cd backend
```

On Windows, run:

```bash
mvnw.cmd spring-boot:run
```

On macOS/Linux, run:

```bash
./mvnw spring-boot:run
```

Alternatively, if Maven is installed:

```bash
mvn spring-boot:run
```

The backend runs at:

```text
http://localhost:8080
```

### 4. Run the frontend

Open another terminal in the frontend directory:

```bash
cd frontend
npm install
npm run dev
```

Vite typically starts the frontend at:

```text
http://localhost:5173
```

Open that address in your browser.

## API Overview

The backend exposes student-related REST endpoints under the `/student` base path.

The API supports operations such as:

| Operation | Description |
|---|---|
| Create student | Add a new student record |
| Get students | Retrieve student records with pagination |
| Update student | Modify an existing student record |
| Delete student | Remove a student record |
| Search by name | Find students using a name |
| Filter by gender | Retrieve students matching a gender |
| Filter by city | Retrieve students from a city |
| Filter by age | Retrieve students above a specified age |
| Filter by date of birth | Retrieve students matching a date of birth |

A confirmed example of a paginated request is:

```text
GET /student/get-all?pageNo=0&pageSize=5
```

A confirmed date-of-birth filter example is:

```text
GET /student/get-by-dob?date=YYYY-MM-DD&pageNo=0&pageSize=5
```

The exact paths and parameters for other operations should be checked in the backend controller.

## Student Data

Student information includes fields such as:

- Student ID
- Student name
- Email
- Age
- Phone number
- Date of birth
- Gender
- Address

Address information can include:

- City
- Sub-district
- District
- State
- Country

The backend uses DTOs and validation annotations to validate incoming student data. Examples include required-field checks, email format validation, age limits, date-of-birth validation, and nested address validation.

## Pagination

The paginated response contains information such as:

- `content` – records for the current page
- `pageNo` – current page number
- `pageSize` – number of records per page
- `totalPages` – total number of pages
- `totalElements` – total number of records
- `last` – indicates whether the current page is the last page

The default listing request uses page number `0` and page size `5`.

## Frontend and Backend Communication

The React frontend communicates with the Spring Boot backend using Axios.

The backend API base URL used during local development is:

```text
http://localhost:8080
```

The frontend development server uses:

```text
http://localhost:5173
```

Make sure the backend CORS configuration allows requests from the frontend origin.

## Future Improvements

- Add authentication and role-based authorization.
- Improve error handling and user feedback.
- Add automated unit and integration tests.
- Deploy the frontend and backend.

## Contributing

Contributions and suggestions are welcome. Fork the repository, create a feature branch, and submit a pull request with a clear description of your changes.

## License

Add a license to this repository if you intend to distribute or reuse the project publicly.
