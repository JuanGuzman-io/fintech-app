# Fintech Backend

A Spring Boot application for managing accounts and transactions with PostgreSQL and MongoDB.

## Requirements

- Docker and Docker Compose
- Java 17 and Maven (optional, for local builds outside Docker)

## Environment Variables and Profiles

- **.env file**: Contains `POSTGRES_USER`, `POSTGRES_PASSWORD`, `POSTGRES_DB` for database credentials.
- **Profiles**:
  - `dev`: Uses hardcoded database connections (localhost PostgreSQL and MongoDB).
  - `prod`: Reads database connections from environment variables (`DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASS`, `MONGO_URI`).

## Building and Running

### Local Build (without Docker)

1. Ensure Java 17 and Maven are installed.
2. Run `mvn clean package` in the `backend` directory.
3. Start databases (e.g., via Docker Compose) and set environment variables for `prod` profile.
4. Run `java -jar target/*.jar` (use `--spring.profiles.active=prod` for production).

### Docker Build

1. Build the image: `docker build -t fintech-backend ./backend`
2. Run the container: `docker run -p 8080:8080 -e SPRING_PROFILES_ACTIVE=prod fintech-backend` (set env vars as needed).

### Running with Docker Compose

1. From the project root, run `docker compose up -d --build` to start all services (PostgreSQL, MongoDB, backend).
2. The backend will be available at `http://localhost:8080`.
3. Check logs: `docker compose logs backend`.

## API Structure

Base URL: `http://localhost:8080/api`

### Accounts

- **POST /api/cuentas**  
  Create a new account.  
  Request: `{"nombre": "Savings", "moneda": "USD"}`  
  Response: `{"id": 1, "nombre": "Savings", "moneda": "USD", "creadaEn": "2025-10-21T...", "balance": 0.00}`

- **GET /api/cuentas**  
  List all accounts with balances.  
  Response: `[{"id": 1, "nombre": "Savings", "moneda": "USD", "creadaEn": "2025-10-21T...", "balance": 50.00}]`

- **GET /api/cuentas/{id}**  
  Get account details with balance.  
  Response: `{"id": 1, "nombre": "Savings", "moneda": "USD", "creadaEn": "2025-10-21T...", "balance": 50.00}`

### Transactions

- **POST /api/transacciones**  
  Register a transaction.  
  Request: `{"cuentaId": 1, "monto": 100.00, "tipo": "CREDITO", "descripcion": "Deposit"}`  
  Response: `{"id": 1, "cuentaId": 1, "monto": 100.00, "tipo": "CREDITO", "descripcion": "Deposit", "fecha": "2025-10-21T..."}`

- **GET /api/cuentas/{id}/transacciones**  
  List transactions for an account.  
  Response: `[{"id": 1, "cuentaId": 1, "monto": 100.00, "tipo": "CREDITO", "descripcion": "Deposit", "fecha": "2025-10-21T..."}]`

## Troubleshooting

- **Occupied Ports**: If port 8080 is in use, stop conflicting services or change the port in `docker-compose.yml`.
- **Healthchecks**: Run `docker compose ps` to check service status. Databases must be "healthy" before the backend starts.
- **Reset Volumes**: To clear database data, run `docker compose down -v` and restart.
- **Build Issues**: Ensure Docker has enough resources. For local builds, verify Java and Maven versions.
- **Connection Errors**: Check `.env` variables and ensure databases are running. Use `docker compose logs db_sql` for PostgreSQL issues.