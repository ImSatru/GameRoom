<div align="center">

# 🎮 Game Room Admin API

**API REST para administrar la sala de juegos universitaria**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![JPA](https://img.shields.io/badge/JPA-59666C?style=for-the-badge&logo=hibernate&logoColor=white)
![Estado](https://img.shields.io/badge/estado-en_desarrollo-yellow?style=for-the-badge)

[Acerca de](#-acerca-del-proyecto) •
[Modelo](#-modelo-de-dominio) •
[Estructura](#-estructura) •


</div>

---

## 📖 Acerca del proyecto

Backend para gestionar los estudiantes, juegos, reservas y reportes de una sala de juegos. El frontend se desarrolla en un repositorio aparte.

## ✨ Alcance

- 🕹️ **Juegos:** consolas, ping-pong, aerohockey, futbolito y billar.
- 📅 **Reservas:** por estudiante, con hora de inicio, fin y estado.
- 💿 **Videojuegos:** catálogo para consolas con número de copias.
- 🛠️ **Reportes:** novedades sobre los juegos, pendientes o resueltas.
- 🔐 **Administradores:** usuarios encargados de la sala.

## 🛠️ Tecnologías

Java · Spring Boot · Jakarta Persistence (JPA) · Lombok

## 🧩 Modelo de dominio

```mermaid
erDiagram
    Student ||--o{ Reservation : realiza
    Game ||--o{ Reservation : "se reserva en"
    VideoGame |o--o{ Reservation : "se usa en"
    Game |o--o{ Report : recibe
    Administrator {
        Long id
        String username
        String cedula
    }
```

| Enum | Valores |
|---|---|
| `GameType` | `CONSOLE`, `PINGPONG`, `AIR_HOCKEY`, `FOOSBALL`, `BILLIARDS` |
| `ReservationStatus` | `ACTIVE`, `FINISHED` |
| `ReportStatus` | `PENDING`, `RESOLVED` |

## 📂 Estructura

```
org.sideichow.gameroomadminapi
├── GameRoomAdminApiApplication.java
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

