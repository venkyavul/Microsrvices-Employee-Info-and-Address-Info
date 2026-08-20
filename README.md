# Microservices - Employee Info and Address Info

A **Spring Boot Microservices** project that manages Employee Information and Address Information using separate microservices. The Employee Info Service communicates with the Address Info Service using **REST APIs and RestTemplate**.

## 📌 Project Overview

This project demonstrates the basic implementation of **Microservices Architecture** using Spring Boot.

The application is divided into two independent services:

* **Employee Info Service** – Manages employee information.
* **Address Info Service** – Manages employee address information.

The Employee Info Service uses **RestTemplate** to communicate with the Address Info Service and retrieve the corresponding address details.

## 🏗️ Project Architecture

```text
                         Client
                           |
                           | HTTP Request
                           v
                +----------------------+
                |  Employee Info       |
                |  Microservice        |
                +----------------------+
                           |
                           | RestTemplate
                           | REST API
                           v
                +----------------------+
                |  Address Info        |
                |  Microservice        |
                +----------------------+
                           |
                           v
                     MySQL Database
```

## 📂 Project Structure

```text
Microsrvices-Employee-Info-and-Address-Info/
│
├── EmployeeInfo/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   ├── mvnw
│   └── mvnw.cmd
│
├── AddressInfo/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   └── resources/
│   │   └── test/
│   ├── pom.xml
│   ├── mvnw
│   └── mvnw.cmd
│
└── README.md
```

## 🛠️ Technologies Used

### Backend

* Java
* Spring Boot
* Spring Web
* Spring Data JPA
* Hibernate
* REST APIs
* RestTemplate
* Maven

### Database

* MySQL

### Development Tools

* Eclipse / IntelliJ IDEA
* MySQL Workbench
* Postman
* Git
* GitHub

## 🔹 Employee Info Microservice

The Employee Info Service manages employee-related information.

### Responsibilities

* Create employee records
* Retrieve employee information
* Update employee information
* Delete employee information
* Communicate with the Address Info Service
* Retrieve address information using RestTemplate

### Example Employee Information

```text
Employee ID
Employee Name
Email
Department
Salary
Mobile Number
```

## 🔹 Address Info Microservice

The Address Info Service manages employee address information.

### Responsibilities

* Store address information
* Retrieve address details
* Update address information
* Delete address information
* Provide address details through REST APIs

### Example Address Information

```text
Address ID
Employee ID
House Number
Street
City
State
Pincode
```

## 🔄 Microservice Communication

The Employee Info Service communicates with the Address Info Service using **RestTemplate**.

```text
Employee Info Service
        |
        | HTTP Request
        | RestTemplate
        v
Address Info Service
        |
        | Response
        v
Employee Info Service
```

For example:

```text
GET /employee/{id}
        |
        v
Employee Service
        |
        | RestTemplate
        v
Address Service
        |
        v
Employee + Address Response
```

## 🔗 REST API

### Employee Service

| Method | Endpoint         | Description              |
| ------ | ---------------- | ------------------------ |
| GET    | `/employee/{id}` | Get employee information |
| POST   | `/employee`      | Add employee             |
| PUT    | `/employee/{id}` | Update employee          |
| DELETE | `/employee/{id}` | Delete employee          |

### Address Service

| Method | Endpoint        | Description             |
| ------ | --------------- | ----------------------- |
| GET    | `/address/{id}` | Get address information |
| POST   | `/address`      | Add address             |
| PUT    | `/address/{id}` | Update address          |
| DELETE | `/address/{id}` | Delete address          |

> Update the endpoint names above according to the actual controller mappings in your project.

## 🗄️ Database Configuration

Create a MySQL database:

```sql
CREATE DATABASE microservices_db;
```

Example `application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/microservices_db
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

Configure the appropriate database name, username, password, and server port for each microservice.

## ▶️ How to Run the Project

### 1. Clone the Repository

```bash
git clone https://github.com/venkyavul/Microsrvices-Employee-Info-and-Address-Info.git
```

### 2. Run Address Info Service

Open the `AddressInfo` project in Eclipse or IntelliJ IDEA and run the Spring Boot application.

### 3. Run Employee Info Service

Open the `EmployeeInfo` project and run the Spring Boot application.

### 4. Test the APIs

Use **Postman** or any REST API client to test the Employee and Address endpoints.

## 🔍 Example Flow

```text
1. Client requests employee information
             ↓
2. Employee Info Service receives request
             ↓
3. Employee Info Service calls Address Info Service
             ↓
4. RestTemplate sends HTTP request
             ↓
5. Address Info Service returns address details
             ↓
6. Employee Info Service combines the information
             ↓
7. Response returned to the client
```

## 🎯 Key Concepts Demonstrated

* Microservices Architecture
* Spring Boot
* RESTful Web Services
* Inter-Service Communication
* RestTemplate
* Spring Data JPA
* Hibernate
* MySQL Database Integration
* Maven Project Management
* JSON Request and Response
* CRUD Operations

## 🚀 Future Enhancements

* Spring Cloud Eureka Service Discovery
* API Gateway
* Spring Cloud Config Server
* OpenFeign Client
* Circuit Breaker using Resilience4j
* JWT Authentication and Authorization
* Docker Containerization
* Centralized Logging
* Distributed Tracing

## 👨‍💻 Author

**Venkateswara Reddy Avula**

Java Full Stack Developer | Java | Spring Boot | React.js | MySQL

## 📄 License

This project is developed for **learning and portfolio purposes**.
