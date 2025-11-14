Basic Classroom Booking System API

A RESTful API for a classrom and lab booking system. This project allows you to manage rooms, register users and create time-aware bookings,
implementing a logic that prevents scheduling conflicts. 
Built with: Java and Spring Boot.

Features: 
-REST API - For managing rooms, users and bookings (CRUD operations).
-Secure API - Implements Spring Security for a more secure authentification and role-based authorization (ADMIN / STUDENT).
-User Roles - "ADMIN" - Can create, read, update and delete rooms.
              "STUDENT" - Can browse the existing rooms and create new bookings.
-Password Encryption - Usernames and passwords are securely stored using BCrypt.
-Logic Validation - It prevents conflicts by checking for overlapping time slots for the same room. 

Techs: 
-Java 17
-Spring Boot 3
-Spring Web
-Spring Data JPA
-Spring Security
-H2 Database
-Lombok
-Maven

