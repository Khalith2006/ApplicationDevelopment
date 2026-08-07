# Virtual Event Hosting Platform

## Overview

The Virtual Event Hosting Platform is a full-stack web application developed to simplify the management of virtual events. It enables organizers to create and manage events, while participants can register, attend sessions, interact through chat, polls, Q&A, and provide feedback.

The backend is built using Spring Boot with REST APIs and JWT Authentication. The frontend is developed using React, and MySQL is used as the relational database.

---

## Features

- User Registration and Login
- JWT Authentication and Authorization
- Event Creation and Management
- Event Registration
- Live Session Management
- Live Chat
- Polls and Q&A
- Notifications
- Feedback System
- Analytics Dashboard

---

## Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- JWT Authentication
- Maven

### Frontend
- React
- HTML
- CSS
- JavaScript

### Database
- MySQL

### Tools
- Git
- GitHub
- Postman
- VS Code

---
---

## Project Structure

```
Virtual-Event-Hosting-Platform
│
├── reactapp/
│   ├── src/
│   ├── public/
│   └── package.json
│
├── springapp/
│   ├── src/main/java
│   ├── src/main/resources
│   ├── pom.xml
│   └── mvnw
│
└── README.md
```

---

## REST API Modules

- Authentication
- User Management
- Event Management
- Registration Management
- Feedback Management
- Notification Management
- Analytics

---



## Backend Architecture

```text
Client
  │
  ▼
REST Controller
  │
  ▼
Service Layer
  │
  ▼
Repository Layer
  │
  ▼
MySQL Database
```


---

## Installation

### Clone the Repository

```bash
git clone https://github.com/Khalith2006/Virtual-Event-Hosting-Platform.git
```

### Backend

```bash
cd springapp
mvn clean install
mvn spring-boot:run
```

### Frontend

```bash
cd reactapp
npm install
npm start
```

---


## Future Enhancements

The following features can be added in future versions of the project:

- Video meeting integration
- Email notification support
- Mobile application
- Admin dashboard with advanced analytics

---

## Author

**Mohammed Khalith O A**

B.E. Computer Science and Engineering

Sri Krishna College of Engineering and Technology

---

## License

This project was developed for academic and learning purposes.
