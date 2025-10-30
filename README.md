# Job Portal System

A comprehensive job portal web application built with Spring Boot, MySQL, and Thymeleaf.

## Features

- User Registration and Authentication (Employer/Applicant roles)
- Employer Features:
  - Post job listings
  - Edit/Delete jobs
  - View applications
  - Update application status
- Applicant Features:
  - Browse and search jobs
  - Apply for jobs with cover letter
  - Track application status
- Search and filter functionality
- Responsive design

## Technologies Used

- Java 17
- Spring Boot 3.2.0
- Spring Security 6
- Spring Data JPA
- MySQL 8.0
- Thymeleaf
- Maven
- Lombok

## Prerequisites

- JDK 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+

## Installation & Setup

1. Clone the repository:
git clone https://github.com/kishorekondeti2/job-portal-system.git
cd job-portal-system

2. Create MySQL database:
CREATE DATABASE job_portal_db;

3. Update database credentials in `src/main/resources/application.properties`:
spring.datasource.username=your_username
spring.datasource.password=your_password

4. Build and run the application:
./mvnw clean install
./mvnw spring-boot:run

5. Access the application at: http://localhost:8080

## Test Credentials

### Employer Account
- Username: `employer1`
- Password: `password123`

### Applicant Account
- Username: `applicant1`
- Password: `password123`

## Project Structure
job-portal-system/
├── src/
│ ├── main/
│ │ ├── java/com/jobportal/
│ │ │ ├── config/ # Security configuration
│ │ │ ├── controller/ # Web controllers
│ │ │ ├── model/ # Entity classes
│ │ │ ├── repository/ # Data repositories
│ │ │ ├── service/ # Business logic
│ │ │ └── JobPortalApplication.java
│ │ └── resources/
│ │ ├── templates/ # Thymeleaf templates
│ │ └── application.properties
│ └── test/
├── database/
│ └── job_portal_db_dump.sql
├── pom.xml
└── README.md

text

## License

MIT License
✅ Final Checklist
 All Java files created in correct package structure

 All HTML templates created in src/main/resources/templates/

 application.properties configured with database credentials

 MySQL database created

 Application builds without errors

 Application runs on http://localhost:8080

 Can register employer account

 Can register applicant account

 Employer can post jobs

 Applicant can browse and apply for jobs

 Search and filter functionality works

 Application status updates work

 Git repository initialized

 Code pushed to GitHub

 README.md created

 Database dump exported