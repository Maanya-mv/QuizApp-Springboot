QuizApp - Spring Boot Backend

A robust, scalable, and RESTful backend service for a Quiz Application built with Spring Boot. This application provides a complete set of APIs to manage quizzes, questions, and user submissions.

## Features

- **Quiz Management**: Create, read, update, and delete quizzes.
- **Question Bank**: Manage multiple-choice questions associated with quizzes.
- **API-Driven**: Fully RESTful API for seamless integration with frontend clients (Web, Mobile).
- **Data Persistence**: Uses a relational database (e.g., H2 for development, MySQL/PostgreSQL for production) via Spring Data JPA.
- **Model Mapper**: Clean data transfer between entity and DTO layers.
- **Layered Architecture**: Follows a standard Controller-Service-Repository pattern for maintainability and testability.

## Tech Stack

- **Backend Framework**: Spring Boot
- **Language**: Java
- **Build Tool**: Maven
- **Database**:
  - **Runtime**: H2 (In-memory, for easy testing) / MySQL / PostgreSQL
  - **ORM**: Spring Data JPA (Hibernate)
- **API Documentation**: Springdoc OpenAPI (Swagger UI)
- **Testing**: JUnit, Mockito, Spring Boot Test

## Prerequisites

Before running this application, ensure you have the following installed:

- **Java JDK** 17 or later
- **Maven** 3.6 or later
- (Optional) A database like **MySQL** or **PostgreSQL** if you switch from the default H2.

## Getting Started

Follow these steps to get the project up and running on your local machine.

### 1. Clone the Repository

```bash
git clone https://github.com/Maanya-mv/QuizApp-Springboot.git
cd QuizApp-Springboot

2. Configure the Database (Optional)

The application is pre-configured to use an in-memory H2 database. You can access the H2 console at http://localhost:8080/h2-console when the app is running.

    JDBC URL: jdbc:h2:mem:quizdb

    Username: sa

    Password: (leave empty)

To use a persistent database like MySQL, update the src/main/resources/application.properties file:
properties

# application.properties for MySQL
spring.datasource.url=jdbc:mysql://localhost:3306/quizapp
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

3. Build and Run the Application

You can run the application using Maven:
bash

mvn spring-boot:run

The application will start on http://localhost:8080.
API Documentation

Once the application is running, you can explore the auto-generated API documentation via Swagger UI:

Swagger UI: http://localhost:8080/swagger-ui.html

Alternatively, you can view the OpenAPI specification in JSON format:
http://localhost:8080/v3/api-docs
Key API Endpoints
Method	Endpoint	Description
GET	/api/quizzes	Get all quizzes
GET	/api/quizzes/{id}	Get a specific quiz by ID
POST	/api/quizzes	Create a new quiz
PUT	/api/quizzes/{id}	Update an existing quiz
DELETE	/api/quizzes/{id}	Delete a quiz
GET	/api/quizzes/{quizId}/questions	Get all questions for a quiz
POST	/api/questions	Create a new question
POST	/api/submit	Submit answers and get a score


Project Structure
src/main/java/com/maanya/quizapp/
├── controller/     # REST API Controllers
├── service/        # Business logic layer
├── repository/     # Data access layer (JPA Repositories)
├── model/          # JPA Entities (e.g., Quiz, Question)
├── dto/            # Data Transfer Objects
└── config/         # Configuration classes (e.g., ModelMapper)

Testing
Run the unit and integration tests with Maven:
bash
mvn test

Contributing
Contributions are welcome! Please feel free to submit a Pull Request.
    Fork the project.
    Create your feature branch (git checkout -b feature/AmazingFeature).
    Commit your changes (git commit -m 'Add some AmazingFeature').
    Push to the branch (git push origin feature/AmazingFeature).
    Open a Pull Request.

License
This project is licensed under the MIT License - see the LICENSE file for details.
Author
Maanya M V
    GitHub: @Maanya-mv

