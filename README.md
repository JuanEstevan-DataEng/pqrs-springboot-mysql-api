# PQRS REST API — Spring Boot + MySQL

A REST backend for a **PQRS** system (*Petitions, Complaints, Claims and Requests*) built with
**Spring Boot** over a **relational MySQL** database. It ships with the **complete SQL data model**
(schema, seed data, triggers, and a stored procedure) plus a layered backend with its own exception
handling. Relational counterpart of the
[MongoDB version](../Project_PQRS_MONGO_DB-AD).

**Stack:** Java · Spring Boot · Spring Data JPA / Hibernate · Maven · MySQL

## Repository layout

```
├── sql/        # complete MySQL data model (run in numeric order)
├── backend/    # Spring Boot application (Maven)
└── README.md
```

## 1. Database — run the SQL scripts in order

The `sql/` folder contains the full model; execute the scripts **in their numeric order**:

| # | Script | Purpose |
|---|---|---|
| 0 | `0- SCRIPT bd_adproyecto.sql` | Schema creation (`bd_adproyecto` database + tables) |
| 1 | `1- DATOS ADMIN.sql` | Seed: admin users |
| 2 | `2- DATOS USUARIOS.sql` | Seed: users |
| 3 | `3- SOLICITUDES Y EVIDENCIAS.sql` | Seed: requests and evidence |
| 4 | `4- RESPUESTA Y REPLICAS.sql` | Seed: responses and replies |
| 5 | `5- CONSULTAS SQL.sql` | Analytical / verification queries |
| 6 | `6-TRIGGERS.sql` | Triggers |
| 7 | `7- PROCEDIMIENTO.sql` | Stored procedure |

## 2. Backend

Layered architecture (`Model` / `Repository` / `Service` / `Controller`) with a dedicated exception
layer (`GlobalExceptionHandler`, `RecursoNoEncontradoException`, …) under `backend/src/main/java`.

Database credentials are **not** hardcoded — they are read from environment variables (see
`backend/src/main/resources/application.properties`). Set them before running:

```bash
export DB_USER="root"
export DB_PASSWORD="<your-password>"
# optional: export DB_URL="jdbc:mysql://localhost:3306/bd_adproyecto?useSSL=false&serverTimezone=America/Bogota"

cd backend
./mvnw spring-boot:run
```

The API starts on <http://localhost:8080>.

---
**Course:** Data Storage (Almacenamiento de Datos) — Data Engineering & AI, Universidad Autónoma de Occidente.
