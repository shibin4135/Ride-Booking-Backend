# Ride Booking Backend

A simplified ride-hailing backend system built using Spring Boot, simulating core functionality of platforms like Uber.

---
# Overview

This project implements a backend system where users can request rides and drivers are automatically assigned.
It focuses on real-world backend challenges like concurrency, state management, and performance optimization.

---

# Features

* Ride lifecycle management
  `REQUESTED → ACCEPTED → STARTED → COMPLETED`

* Automatic driver assignment using Redis

* Concurrency handling using optimistic locking

* Transaction management for data consistency

* RESTful APIs with validation and exception handling

* Dockerized for easy deployment

---
### Ride Flow

1. User requests a ride
2. System fetches an available driver from Redis
3. Driver is assigned → ride moves to ACCEPTED
4. Ride starts → STARTED
5. Ride ends → COMPLETED

---

###  Key Design 

#### 1. Redis for Driver Allocation

* Available drivers are stored in Redis (list)
* Fast retrieval → reduces database load

#### 2. Optimistic Locking

* Implemented using @Version
* Prevents multiple drivers being assigned to the same ride

#### 3. Transaction Management

* Ensures atomic updates:

    * Driver availability
    * Ride assignment

##  Tech Stack

* Backend: Spring Boot
* Database: MySQL
* Caching: Redis
* Containerization: Docker

##  How to Run

### 🔹 Using Docker

```bash
mvn clean package
docker-compose up --build
```


## ⚠️ Edge Cases Handled

* No drivers available
* Invalid ride state transitions
* Duplicate ride actions
* Concurrent driver assignment

---

##  Future Improvements

* Location-based driver matching
* Real-time tracking (WebSockets)
* Payment integration
* Microservices architecture

---

##  What I Learned

* Handling concurrency in backend systems
* Designing state machines for real-world flows
* Using Redis for performance optimization
* Writing clean, layered backend architecture

---

## Author

Backend project built as part of system design and Spring Boot practice.
