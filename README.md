# Interview Scheduler

A Spring Boot web application designed for managing and scheduling job candidate interviews efficiently.

## 🚀 Features

- **Dashboard View (`/`)**: Display a list of all scheduled interviews including candidate details, position, and date/time.
- **Add Interview (`/add`)**: Schedule a new candidate interview via a responsive web form.
- **Database Integration**: Powered by Spring Data JPA and MySQL for persistent storage.

## 🛠️ Technology Stack

- **Java**: 17
- **Framework**: Spring Boot 3.2.2
- **View Engine**: Thymeleaf HTML templates
- **Database**: MySQL 8.x with Spring Data JPA / Hibernate
- **Build Tool**: Maven

## 📋 Prerequisites

Before running the application, ensure you have installed:

- [JDK 17 or higher](https://www.oracle.com/java/technologies/downloads/)
- [Apache Maven](https://maven.apache.org/)
- [MySQL Server](https://dev.mysql.com/downloads/mysql/)

## 🗄️ Database Setup

1. Start your MySQL Server.
2. Create the database named `interview_scheduler`:
   ```sql
   CREATE DATABASE interview_scheduler;
   ```
3. Import or execute the database table schema from `interview_scheduler.sql`:
   ```bash
   mysql -u root -p interview_scheduler < interview_scheduler.sql
   ```
4. Configure database credentials in `src/main/resources/application.properties` if your MySQL username/password differs from default:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/interview_scheduler
   spring.datasource.username=root
   spring.datasource.password=your_password
   ```

## ⚙️ How to Build and Run

### Run using Maven Plugin
```bash
mvn spring-boot:run
```

### Build WAR / JAR package
```bash
mvn clean package
java -jar target/interview-scheduler.war
```

Once started, navigate to `http://localhost:8080` in your web browser.

## 📁 Directory Structure

```
interview-scheduler/
├── src/
│   ├── main/
│   │   ├── java/com/example/interviewscheduler/
│   │   │   ├── InterviewSchedulerApplication.java
│   │   │   ├── controller/
│   │   │   │   └── InterviewController.java
│   │   │   ├── model/
│   │   │   │   ├── Interview.java
│   │   │   │   ├── Schedule.java
│   │   │   │   └── User.java
│   │   │   └── repository/
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── index.html
│   │           └── add.html
├── interview_scheduler.sql
├── pom.xml
└── README.md
```

## 📄 License

This project is open-source and available under the [MIT License](LICENSE).
