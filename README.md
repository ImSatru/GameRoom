<div align="center">

# 🎮 Game Room Admin API

**REST API for managing a university game room**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-4169E1?style=for-the-badge&logo=postgresql&logoColor=white)
![Status](https://img.shields.io/badge/status-in_development-yellow?style=for-the-badge)

[Overview](#-overview) •
[Domain model](#-domain-model) •
[Project structure](#-project-structure) •
[Getting started](#-getting-started)


</div>

---

## 📖 Overview

Backend for managing students, games, reservations, and incident reports in a university game room. The frontend is maintained in a separate repository.

## ✨ Scope

- 🕹️ **Games:** consoles, ping-pong, air hockey, foosball, and billiards.
- 📅 **Reservations:** associated with students and games, with start time, end time, and status.
- 💿 **Video games:** console catalog with a number of available copies.
- 🛠️ **Reports:** pending or resolved issues associated with games.
- 🔐 **Administrators:** account records for game-room staff.

## 🛠️ Technologies

- Java 25
- Spring Boot 4.2.1
- Spring Data JPA
- Spring Validation
- Spring Web MVC
- PostgreSQL
- Lombok
- Maven

## 🧩 Domain model

```mermaid
erDiagram
    Student ||--o{ Reservation : makes
    Game ||--o{ Reservation : is_reserved_for
    VideoGame |o--o{ Reservation : may_be_used_in
    Game |o--o{ Report : has
    Administrator {
        Long id
        String username
        String password
        String cedula
    }
    Student {
        Long id
        String name
        String cedula
        String faculty
    }
    Game {
        Long id
        Integer number
        GameType category
        Boolean active
    }
    VideoGame {
        Long id
        String name
        int copies
    }
    Reservation {
        Long id
        LocalDateTime startTime
        LocalDateTime endTime
        ReservationStatus status
    }
    Report {
        Long id
        String title
        LocalDateTime reportDate
        String description
        ReportStatus status
    }
```

| Enum | Values |
|---|---|
| `GameType` | `CONSOLE`, `PINGPONG`, `AIR_HOCKEY`, `FOOSBALL`, `BILLIARDS` |
| `ReservationStatus` | `ACTIVE`, `FINISHED` |
| `ReportStatus` | `PENDING`, `RESOLVED` |

## 📂 Project structure

```
org.sideichow.gameroomadminapi
├── GameRoomAdminApiApplication.java
├── controller
├── service
├── repository
└── model
    ├── Administrator.java
    ├── Game.java
    ├── Report.java
    ├── Reservation.java
    ├── Student.java
    ├── VideoGame.java
    └── enums
        ├── GameType.java
        ├── ReportStatus.java
        └── ReservationStatus.java
```

## 🚀 Getting started

1. Install JDK 25 and Maven.
2. Configure a PostgreSQL database.
3. Set the database environment variables required by `application.properties`:
   - `DB_CONNECTION`
   - `DB_USERNAME`
   - `DB_PASSWORD`
4. Run the application:

```powershell
.\mvnw spring-boot:run
```
