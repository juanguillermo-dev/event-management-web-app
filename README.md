# Event Management Web App

A full-stack web application for organizing events, developed as a team project for a Software Development course. The system allows users to browse events, hire service packages from providers, and manage locations — with a complete REST API backend and a responsive Angular frontend.

## Overview

The application follows a layered backend architecture (Controller → Service → Repository) built with Spring Boot, and an Angular frontend that consumes the API. All API endpoints were validated with Postman test collections integrated into a Jenkins CI/CD pipeline.

## Tech Stack

| Layer | Technology |
|-------|-----------|
| Backend | Java, Spring Boot, JPA/Hibernate |
| Frontend | Angular, TypeScript, HTML, CSS |
| Testing | JUnit, Postman collections |
| Build | Maven (backend), npm (frontend) |
| CI/CD | Jenkins, SonarQube |
| Database | H2 (development) |

## Project Structure

```
event-management-web-app/
└── Espacio Trabajo Final/
    ├── Repo Eventos Back/          # Spring Boot REST API
    │   └── src/main/java/.../
    │       ├── controllers/        # REST endpoints
    │       ├── services/           # Business logic
    │       ├── entities/           # JPA entities
    │       ├── dto/                # Data Transfer Objects
    │       └── repositories/       # Data access layer
    ├── Repo Eventos Front/         # Angular SPA
    │   └── src/app/
    │       ├── components/         # UI components
    │       ├── services/           # HTTP client services
    │       └── modules/            # Feature modules
    └── collections/                # Postman test collections
```

## Domain Model

The application manages the following entities and their relationships:

- **Evento** — the core entity; has a location, packages, services, users, and comments
- **Paquete** — a bundle of services that can be added to an event
- **Servicio** — individual services offered by providers
- **Proveedor** — a company or individual offering services at events
- **Ubicación** — venues associated with events and providers
- **Usuario** — registered users who create or attend events
- **Comentario** — user reviews attached to events

## API Highlights

Key REST endpoints follow the pattern `/api/{entity}` and `/api/{entity}/{id}/{relation}`:

```
GET    /api/eventos
POST   /api/eventos
GET    /api/eventos/{id}/paquetes
POST   /api/eventos/{id}/servicios/{servicioId}
GET    /api/proveedores/{id}/ubicaciones
...
```

All endpoints are documented and testable via the included Postman collections.

## Running the Backend

```bash
cd "Repo Eventos Back/ISIS2603_202310_S3_E5_OrganizacionEventos_Back"
./mvnw spring-boot:run
```

## Running the Frontend

```bash
cd "Repo Eventos Front/ISIS2603_202310_S3_E5_OrganizacionEventos_Front"
npm install
ng serve
```

The app will be available at `http://localhost:4200`.

## Course

Software Development — Universidad de los Andes