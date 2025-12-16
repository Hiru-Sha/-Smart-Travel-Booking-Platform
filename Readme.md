🌍 Smart Travel Booking Platform
ITS 4243 – Microservices and Cloud Computing | Assignment 02

University of Sri Jayewardenepura – Faculty of Technology – Department of ICT

📌 1. Project Introduction

This project is a distributed Smart Travel Booking Platform built using Spring Boot microservices architecture.
It consists of six independent microservices, each running on a separate port with its own database, and communicating via:

✅ REST Controllers

✅ WebClient

✅ Feign Client

❌ No RestTemplate (Strict Assignment Rule)

The Booking Service acts as the Main Orchestrator that coordinates all other services.

🧩 2. Microservices Overview
Service Name	Port	Database	Responsibility	Communication
User Service	8081	H2	Manage users	Booking → User via WebClient
Flight Service	8082	H2	Flight availability & pricing	Booking → Flight via Feign Client
Hotel Service	8083	H2	Hotel availability & pricing	Booking → Hotel via Feign Client
Booking Service	8084	H2	Main Orchestrator	Calls all services
Payment Service	8085	H2	Handle payments	Booking → Payment via WebClient
Notification Service	8086	H2	Stores & sends notifications	Booking → Notification via WebClient
🛠️ 3. Technologies Used

Java 17

Spring Boot 3.3.x

Spring Web

Spring WebFlux (WebClient)

OpenFeign

Spring Data JPA

H2 Database

Maven

Swagger / SpringDoc OpenAPI

Postman

📁 4. Project Folder Structure
smart-travel-platform/
├── user-service/
├── flight-service/
├── hotel-service/
├── booking-service/
├── payment-service/
└── notification-service/


Each service includes:

controller

service

repository

dto

entity

config

exception

⚙️ 5. How to Run Each Microservice

✅ Open 6 separate terminals:

cd user-service
mvn clean install
mvn spring-boot:run

cd flight-service
mvn clean install
mvn spring-boot:run

cd hotel-service
mvn clean install
mvn spring-boot:run

cd booking-service
mvn clean install
mvn spring-boot:run

cd payment-service
mvn clean install
mvn spring-boot:run

cd notification-service
mvn clean install
mvn spring-boot:run


✅ All services must be running before testing bookings.

🌐 6. Inter-Service Communication Flow
From	To	Method
Booking → User	WebClient	GET
Booking → Flight	Feign	GET
Booking → Hotel	Feign	GET
Booking → Payment	WebClient	POST
Booking → Notification	WebClient	POST
🔄 7. Complete Booking Workflow
Step 1: Client sends booking request
{
  "userId": 1,
  "flightId": 1,
  "hotelId": 1,
  "travelDate": "2025-01-10"
}

Step 2: Booking Service validates user (WebClient)
Step 3: Flight check (Feign)
Step 4: Hotel check (Feign)
Step 5: Calculate total cost
Step 6: Save booking as PENDING
Step 7: Payment processed via Payment Service (WebClient)
Step 8: Booking status updated to CONFIRMED / FAILED
Step 9: Notification sent (WebClient)
🧪 8. Testing Using Postman
Service	Endpoint
User	http://localhost:8081/users/{id}
Flight	http://localhost:8082/flights/{id}
Hotel	http://localhost:8083/hotels/{id}
Booking	http://localhost:8084/bookings
Payment	http://localhost:8085/payments
Notification	http://localhost:8086/notifications
📤 9. Postman Collection

✅ Exported Postman Collection:

/postman/smart-travel-platform.postman_collection.json

🧱 10. Architecture Diagram
                ┌──────────────────┐
                │   User Service   │
                └─────────▲────────┘
                          │ WebClient
                          │
┌───────────────┐   Feign │             Feign   ┌───────────────┐
│ Flight Service │◄────────┤  Booking Service   ├────────►│ Hotel Service │
└───────────────┘         │  (Orchestrator)    │        └───────────────┘
                          │
                          │ WebClient
                          ▼
                 ┌──────────────────┐
                 │ Payment Service  │
                 └─────────▲────────┘
                           │ WebClient
                           ▼
              ┌──────────────────────────┐
              │ Notification Service      │
              │ (H2 Database Logging)     │
              └──────────────────────────┘

✅ 11. Assignment Requirements Checklist

✔ 6 Independent Microservices
✔ Separate databases (H2 used here)
✔ Feign Clients used (Flight & Hotel)
✔ WebClient used (User, Payment & Notification)
✔ REST APIs Only (No RestTemplate)
✔ Swagger / SpringDoc OpenAPI available
✔ Postman Collection Submitted
✔ Architecture Diagram Included
✔ GitHub Submission

👨‍💻 12. Author

K.A.H.R.Kuruwita
ICT Undergraduate
University of Sri Jayewardenepura
GitHub: https://github.com/Hiru-Sha/-Smart-Travel-Booking-Platform.git

✅ End of README