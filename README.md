 # Gym Management System Backend

Student names: Akarabo Ines
Student ID: 28040 
Project name: Gym Management System Backend

 ## About
A Spring Boot REST API that manages a gym: members, trainers, training zones,
disciplines, training sessions and workout logs. It uses Spring Data JPA with
a PostgreSQL database.

## Requirements
- Java 21
- Maven
- PostgreSQL

## Steps to run the API

1. Clone the repository:
   
   git clone https://github.com/Akarabo05/gym-management-system-backend.git
   
2. Open the project in IntelliJ (or any IDE).
3. Create an empty PostgreSQL database named `gym`:
   
   CREATE DATABASE gym;
   
4. Open `src/main/resources/application.properties` and set your own PostgreSQL
   port, username and password:
   
   spring.datasource.url=jdbc:postgresql://localhost:5433/gym
   spring.datasource.username=postgres
   spring.datasource.password=1234
   ```
5. Run the main application class, or run:
   
   mvn spring-boot:run
   
   The tables are created automatically on the first start.
6. The API runs at `http://localhost:8086`. Test it with Postman, for example:
   
   GET http://localhost:8086/api/disciplines/all
   

 ## Main endpoints
- `/api/disciplines`
- `/api/training-zones`
- `/api/trainers`
- `/api/members`
- `/api/training-sessions`
- `/api/workout-logs`
- `/api/dashboard/summary`