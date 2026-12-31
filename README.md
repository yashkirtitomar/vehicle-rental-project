# Vehicle Rental Management System

A vehicle rental backend built with Java, Spring Boot and microservices.

## Services
- Eureka Server (service registry)
- Customer, Vehicle, Driver, Booking, Trip, Payment and Feedback services

## Tech Stack
Java, Spring Boot, Spring Cloud (Eureka, OpenFeign), MySQL, Maven

## Service Communication (OpenFeign)
- Booking → Customer, Vehicle
- Trip → Driver, Vehicle
- Payment → Booking, Customer
- Feedback → Booking, Customer, Trip

## How to Run
1. Start MySQL and create the databases named in each `application.properties`.
2. Set the `DB_PASSWORD` environment variable for each database service.
3. Run `eureka-server` first, then the other services.
