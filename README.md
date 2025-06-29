# 📚 Learning Management System – Exam Enrollment API

A **Spring Boot** based RESTful API that manages students, subjects, and exams for a **Learning Management System (LMS)** with **MySQL** as the database. The service supports enrollment in subjects and registration for exams, along with a fun **Easter Egg feature** that integrates with the Numbers API.

## 🛠️ Tech Stack

* **Java 17+**
* **Spring Boot**
* **Spring Web, Spring Data JPA**
* **MySQL**
* **Lombok**
* **Mockito, JUnit 5**
* **Postman (for API testing)**

## 🚀 How to Run

1. Ensure MySQL is running and a database is created.
2. Set up your `application.properties`:
   server.port=8081

   spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
   spring.datasource.username=your_mysql_username
   spring.datasource.password=your_mysql_password

   spring.jpa.hibernate.ddl-auto=update
3. Run the application:

   ./gradlew bootRun
4. Base Url:

   http://localhost:8081/


## 🧪 API Endpoints

### 📘 Student APIs

| Method | Endpoint                                         | Description                    |
| ------ | ------------------------------------------------ | ------------------------------ |
| POST   | `/students`                                    | Create a new student           |
| GET    | `/students`                                    | Get all students               |
| GET    | `/students/{student_id}`                       | Get student by ID              |
| POST   | `/students/{student_id}/subjects/{subject_id}` | Enroll a student in a subject  |
| POST   | `/students/{student_id}/exams/{exam_id}`       | Register a student for an exam |

### 📗 Subject APIs

| Method | Endpoint                   | Description          |
| ------ | -------------------------- | -------------------- |
| POST   | `/subjects`              | Create a new subject |
| GET    | `/subjects`              | Get all subjects     |
| GET    | `/subjects/{subject_id}` | Get subject by ID    |

### 📙 Exam APIs

| Method | Endpoint                        | Description                  |
| ------ | ------------------------------- | ---------------------------- |
| POST   | `/exam/subjects/{subject_id}` | Create an exam for a subject |
| GET    | `/exams`                      | Get all exams                |
| GET    | `/exams/{exam_id}`            | Get exam by ID               |

### 🥚 Easter Egg API

| Method | Endpoint                                | Description                            |
| ------ | --------------------------------------- | -------------------------------------- |
| GET    | `/easter-egg/hidden-feature/{number}` | Get a number fact from the Numbers API |



## 🧠 Validation & Error Handling

* 404 not found : For non-existent student, subject, or exam
* 400 Bad Request : For invalid input or constraints
* 409 Conflict : for duplicate data if detected.


## 🧪 Testing

Unit and integration tests are included using JUnit 5, Mockito, and MockMvc.

To run tests:

    ./gradlew test

### Included Test Classes:

* ExamServiceImplTest
* StudentServiceImplTest
* SubjectServiceImplTest
* SubjectControllerTest
* StudentControllerTest


### 📁 Project Directory Structure

src/
├── main/
│   ├── java/
│   │   └── com/example/learningnavigator/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entity/
│   │       ├── exception/
│   │       ├── mapper/
│   │       ├── repository/
│   │       ├── service/
│   │       │   ├── impl/
│   │       │   └──
│   │       └── LearningNavigatorApplication.java
│
├── test/
│   ├── java/
│   │   └── com/example/learningnavigator/
│   │       ├── service/
│   │       ├── StudentControllerTest.java
│   │       ├── SubjectControllerTest.java
│   │       └── LearningNavigatorApplicationTest.java

##### Author: 

name: Soumya Prakash Sahoo

email: ssoumyaprakash45@gmail.com.
