# Basic Classroom Booking System API

* A RESTful API for a classrom and lab booking system. This project allows you to manage rooms, register users and create time-aware bookings,
implementing a logic that prevents scheduling conflicts. 

## ✨ Features

* **REST API** for managing Rooms, Users, and Bookings (CRUD operations).
* **Business Logic Validation:** Actively prevents booking conflicts by checking for overlapping time slots for the same room.
* **Secure API:** Implemented **Spring Security** for robust authentication and role-based authorization.
* **User Roles:**
    * `ADMIN`: Can create, read, update, and delete rooms.
    * `STUDENT`: Can browse rooms and create new bookings.
* **Password Encryption:** User passwords are securely stored using **BCrypt**.

## 🛠️ Tech Stack
* **Java 17**
* **Spring Boot 3**
* **Spring Web**
* **Spring Data JPA**
* **Spring Security**
* **H2 Database**
* **Lombok** 
* **Maven** 

