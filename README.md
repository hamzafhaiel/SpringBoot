<div align="center">

<!-- <img src="docs/autoloc-banner.png" alt="AutoLoc banner"> -->
<h1>AutoLoc</h1>
<p>A Spring Boot REST API for managing a vehicle rental agency.</p>

![Java 17](https://img.shields.io/badge/Java-17-ED8B00?style=flat-square)
![Spring Boot 4.1.1](https://img.shields.io/badge/Spring%20Boot-4.1.1-6DB33F?style=flat-square)
![Maven](https://img.shields.io/badge/Build-Maven-C71A36?style=flat-square)
![Last commit](https://img.shields.io/github/last-commit/hamzafhaiel/SpringBoot?style=flat-square)

[Features](#features) · [Architecture](#architecture) · [Quickstart](#quickstart) · [Configuration](#configuration) · [API examples](#api-examples) · [Project structure](#project-structure)

</div>

## Overview

AutoLoc manages agencies, employees, vehicles, customers, reservations, contracts, payments, equipment, and maintenance. OpenAPI describes the API, and Swagger UI lets you try the routes from a browser.

> [!NOTE]
> [TODO: Add a Swagger screenshot showing the customer reservation search.]

## Features

| Area | What the API does |
| --- | --- |
| Rental operations | Manage the nine entities, create a client with reservations, and create a reservation with its contract. |
| Fleet and agencies | Assign equipment and maintenance to vehicles, assign employees to agencies, and filter or sort vehicles with Spring Data queries. |
| Customer search | Find clients by name and vehicle category. A JPQL projection joins clients, reservations, and vehicles, then groups matching reservations under each client. |
| Pricing | Calculate standard, weekend (−10%), long rental (−20%), and corporate (−15%) rates using the Strategy pattern. |
| Validation and DTOs | Validate request DTOs and return field errors as HTTP 400. Employee creation demonstrates manual mapping and MapStruct. |
| Scheduled tasks and logs | At midnight in Tunis, finish expired confirmed reservations and release eligible vehicles. Spring AOP logs service calls and measures execution time. |

## Architecture

~~~mermaid
flowchart TD
    HTTP[Swagger UI or API client] --> REST[REST controllers]
    REST --> DTO[DTO validation and mapping]
    DTO --> SVC[Services]
    SVC --> REPO[Spring Data repositories]
    REPO --> DB[(MySQL or MariaDB)]
    JOB[Reservation scheduler] --> SVC
    AOP[Logging and performance aspects] -.-> SVC
~~~

- Controllers use request and response DTOs. Services apply business rules, and repositories handle database access.
- The customer search selects only the needed fields in JPQL. The service groups the rows by client ID to keep each client's reservations together.
- The scheduler keeps reservation history. A rented vehicle becomes available only when it has no other active reservation.

| Stack | Components |
| --- | --- |
| Language and build | Java 17, Maven |
| API | Spring Web, SpringDoc OpenAPI, Swagger UI |
| Persistence | Spring Data JPA, Hibernate, MySQL Connector/J |
| Validation and mapping | Jakarta Bean Validation, Lombok, MapStruct |

## Quickstart

1. Install **JDK 17** and start a **MySQL or MariaDB** server.
2. Open the project as a Maven project in IntelliJ IDEA and run [the Spring Boot application class](src/main/java/tn/esprit/spring/AutoLocationHamzaFhaielApplication.java). From a terminal with Maven installed, run:

   ~~~bash
   mvn spring-boot:run
   ~~~

3. Open the application's Swagger path **/swagger-ui/index.html**. The OpenAPI document is at **/v3/api-docs**. If you configured a servlet context path, prepend it to both paths.

> [!TIP]
> Start with **GET /vehicules/listall** to see which vehicle IDs and categories are available. The customer search needs a reservation associated with both a client and a vehicle.

## Configuration

The default database is **autoloc_db**. Connection settings are defined in [application.properties](src/main/resources/application.properties). Hibernate uses **ddl-auto=update** for local development. JDBC can create the database if the configured account has permission. An [optional SQL script](sql/autoloc_db.sql) is also available.

| Environment variable | Required | Purpose |
| --- | --- | --- |
| **DB_USERNAME** | If the local default differs | Database account used by JDBC. |
| **DB_PASSWORD** | If the database account requires it | Password for the database account. |

## API examples

| Method | Route | What to send |
| --- | --- | --- |
| GET | **/clients/recherche/reservations-vehicules** | **nom**, **prenom**, and **cv**, for example **cv=CITADINE**. |
| GET | **/vehicules/{id}/tarif** | **type=ENTREPRISE** and **jours=3**, with an existing vehicle ID. |
| POST | **/employes** or **/employes/mapstruct** | **nom**, **prenom**, and **role** (**AGENT** or **MANAGER**). |
| POST | **/clients/ajouterreservationclient** | Client details and a **reservations** array. To link a vehicle, include **vehicule: { "idVehicule": 1 }** in a reservation and use an existing ID. |
| POST | **/reservations/ajouterreservationcontrat** | Reservation details and a nested **contrat** object. |

<details>
<summary><b>Example customer search</b></summary>

~~~http
GET /clients/recherche/reservations-vehicules?nom=Ali&prenom=Sami&cv=CITADINE
~~~

The result is a list of matching clients. Each client has a **reservations** array containing the reservations for the chosen vehicle category. A search with no match returns **[]**.

</details>

<details>
<summary><b>Assignment routes</b></summary>

Use **PUT** with the IDs in the path:

- **/employes/affecterAgence/{idAgence}/{idEmploye}**
- **/vehicules/affecterEquipement/{idv}/{ideq}**
- **/maintenances/affecterMaintenanceVehicule/{idm}/{idV}**

</details>

## Project structure

<details>
<summary><b>View the directory tree</b></summary>

~~~text
src/main/java/tn/esprit/spring/
├── config/           Logging and performance aspects
├── domain/           JPA entities and enums
├── dto/              Request, response, and projection DTOs
├── mapper/           Manual and MapStruct mapping
├── repository/       Spring Data repositories and JPQL
├── scheduler/        Reservation expiration job
├── service/          Business rules and pricing strategies
└── web/controller/  REST endpoints and error handling
src/main/resources/   Application configuration
src/test/             API integration tests
docs/                 Course workshop notes
sql/                  Optional database setup script
~~~

</details>

Run **mvn verify** to build and run the integration tests. They use an in-memory H2 database. See the [GoF and SOLID workshop notes](docs/atelier-gof-solid.md) for the reasoning behind the validation and pricing design.

<div align="center">

[Back to top](#autoloc)

</div>
