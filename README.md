# Organizer Backend API (Spring Boot 3.x)

## 🚀 Features
- Register organizers
- Auto-generate organizer code (e.g., ORG00001)
- Search by name/email/phone
- Pagination
- Validation
- Exception handling
- REST API design
- H2 in-memory database

## 🛠️ Tech Stack
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- MYSQL Database
- Maven

## ▶️ Run Application



## 📌 API Endpoints

### Create Organizer

POST /api/organizers

### Get Organizer by ID

GET /api/organizers/{id}

### Search Organizer

GET /api/organizers/search?q=abc&page=0&size=10
