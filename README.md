# RESTful API for Security Testing

This RESTful API was developed between 2023 and 2024 to support my Capstone Project (*Trabalho de Conclusão de Curso* — TCC) at Feevale University. This project marks my first hands-on experience building a Spring Boot application with security controls.

## Overview & Endpoints

The API currently provides endpoints for:
- Welcome page
- User/Client registration
- Authentication
- Authorization
- Viewing user profile
- Updating user profile
- Deleting user profile

Because I chose not to build a graphical user interface (GUI) for this API, **Postman** was used to send requests, test endpoints, and interact with the application.

## Architecture & Security Testing

- **Hexagonal Architecture:** After evaluating the project scope and objectives, Hexagonal Architecture was chosen as the best fit to decouple core business logic from external frameworks, persistence, and delivery mechanisms.
- **Security Assessment with OWASP ZAP:** Once the initial API was implemented, extensive security scans and tests were performed using **OWASP Zed Attack Proxy (ZAP)**. Each finding was analyzed and researched to apply appropriate mitigations, resulting in the hardened API present in this repository.

## Tech Stack

- **Language & Framework:** Java 17, Spring Boot 3.2.3, Spring Security, Spring Data JPA, Spring Validation
- **Database:** PostgreSQL
- **Security & Rate Limiting:** Auth0 `java-jwt`, Bucket4j
- **Mapping, Boilerplate & Docs:** MapStruct, Lombok, Springdoc OpenAPI (`/v3/api-docs`)
- **Build & Testing:** Maven (`mvnw` / `mvnw.cmd`), Spring Boot Test, OWASP ZAP, Postman

## Environment Variables

Sensitive credentials and security secrets are externalized via environment variables rather than hardcoded in `application.properties`:

| Variable | Description | Example Value |
| :--- | :--- | :--- |
| `DB_URL` | JDBC connection string for the PostgreSQL database. | `jdbc:postgresql://localhost:5432/restapi_db` |
| `DB_USER` | Username used to authenticate with the PostgreSQL database. | `postgres` |
| `DB_PASSWORD` | Password associated with `DB_USER` for database access. | `your_strong_db_password` |
| `API_SECRET` | Secret key used by the API security token mechanism. | `replace_with_a_strong_random_secret` |
| `JWT_SECRET` | Cryptographic signing secret used to generate and validate JWT tokens. | `replace_with_another_strong_random_secret` |

> **Note:** `jwt.expiration` is currently set to `3600000` ms (1 hour) in `application.properties` and can be adjusted as needed for your environment.

## Getting Started

To run, inspect, or experiment with the project locally:

1. Clone the repository to your local machine.
2. Set the required environment variables listed above in your system or IDE run configuration.
3. Open the project in your preferred IDE—**Spring Tool Suite 4** was used during development.
4. Run the application and test the endpoints using Postman.
