# Olympic Sports Database System

A Spring Boot web application for managing Olympic Event Participation and Results. Built as Homework 3 for the Databases course (Variant 61: Olympic Sports).

Reference application: [flights-db-hw-3](https://github.com/stpavliuk/flights-db-hw-3).

## Domain

The system covers Olympic Event Participation and Results Management, including:
- **Athlete Management** — register, update, and manage athlete profiles
- **Participation Registration** — register athletes for Olympic events
- **Result Entry** — record competition results and assign medals
- **Reports** — Athlete Roster, Event Results, Medal Table, Athlete Performance

## Stakeholders

- **Athlete** — views personal schedules, results, and performance history
- **Official** — manages registrations, records results, generates reports
- **Coach** — registers athletes for events, manages training assignments

## Stack

- Java 21+
- Gradle
- Spring Boot 3.4.3
- Spring Data JDBC
- Thymeleaf
- MySQL 8.4

## Project Structure

```
src/main/java/org/example/app/
├── athlete/
│   ├── Athlete.java              # Athlete entity
│   ├── AthleteController.java    # CRUD controller for /athletes
│   └── AthleteRepository.java    # Athlete data access
├── participation/
│   ├── Participation.java        # Participation entity
│   ├── ParticipationController.java  # CRUD controller for /participations
│   └── ParticipationRepository.java  # Participation data access
├── result/
│   ├── Result.java               # Result entity
│   ├── ResultController.java     # CRUD controller for /results
│   └── ResultRepository.java     # Result data access
├── report/
│   ├── ReportService.java        # Report queries (SQL aggregation)
│   └── ReportController.java     # Report endpoints /reports/*
├── IndexController.java          # Home page redirect
├── ErrorControllerAdvice.java    # Global error handling
└── TemplateApplication.java      # Spring Boot entry point

src/main/resources/
├── templates/
│   ├── athlete/                   # list.html, create.html, edit.html, report.html
│   ├── participation/             # list.html, create.html, edit.html
│   ├── result/                    # list.html, create.html, edit.html
│   ├── report/                    # event-results.html, medal-table.html, athlete-performance.html
│   ├── common/                    # layout.html, error.html
│   └── index.html                 # Home page
├── schema.sql                     # Database schema (14 tables)
├── data.sql                       # Seed data
└── application.properties         # Database connection config
```

## Forms (Data Manipulation)

| Form | Route | Operations |
|------|-------|------------|
| Athlete Management | `/athletes` | Add, Update, Delete (cascade to Participation → Result) |
| Participation Registration | `/participations` | Add, Update, Delete (cascade to Result) |
| Result Entry | `/results` | Add, Update, Delete |

## Reports

| Report | Route | Data Sources |
|--------|-------|-------------|
| Athlete Roster | `/athletes/report` | Athlete |
| Event Results | `/reports/event-results` | Event → Participation → Result → Athlete → Venue |
| Medal Table | `/reports/medal-table` | Result → Participation → Athlete → Country |
| Athlete Performance | `/reports/athlete-performance` | Athlete → Participation → Result → Event → Country |

## Database Schema

The database `olympic_sports` contains 14 tables with full referential integrity:

**Core entities:** Country, Sport, Venue, Person, Personnel
**Athlete subsystem:** Athlete, Participation, Result, Schedule
**Staff subsystem:** Coach, HeadCoach, AssistantCoach, Official, OfficialEvent, AthleteCoach

CASCADE rules: `Athlete → Participation → Result`

## Local Setup

### Prerequisites

- Java 21+
- MySQL 8.4 running on localhost:3306
- Database `olympic_sports` created

### Configuration

Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/olympic_sports
spring.datasource.username=root
spring.datasource.password=password
```

### Run

```bash
./gradlew bootRun
```

Or in IntelliJ IDEA:
1. *File → Project Structure → Project* — verify **SDK 21+**
2. *Settings → Build Tools → Gradle* — set **Gradle JVM** to **Project SDK**
3. Run `TemplateApplication.java`

Open: `http://localhost:8080`

## How It Was Built

This project started from the [Spring MVC Database Template](https://github.com/stpavliuk/flights-db-hw-3) and was adapted for the Olympic Sports domain:

1. Replaced `Item` entity with real domain entities (Athlete, Participation, Result)
2. Replaced `schema.sql` with the full Olympic Sports schema (14 tables)
3. Added report functionality via `ReportService` with multi-table JOIN and aggregation queries
4. Extended controllers and Thymeleaf templates for all CRUD operations
5. Connected to existing local MySQL database instead of Docker Compose

## References

- [Original template repository](https://github.com/stpavliuk/flights-db-hw-3)
- Ermolayev, V. (2026) Databases. Homework 3 Guidelines. AppS UCU.
- Ermolayev, V., Pavliuk, S. (2026) Databases. Labs 9-12. Working Materials. AppS UCU.