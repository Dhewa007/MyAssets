## Asset Management System (Java / Spring Boot)

Enterprise-grade Asset Management System built with **Java 21**, **Spring Boot**, **JWT Security**, **PostgreSQL**, **JPA/Hibernate**, **Lombok**, **MapStruct**, **OpenAPI**, and **Docker**.

### Tech Stack

- Java 21, Spring Boot 3
- Spring Security (JWT)
- Spring Data JPA / Hibernate
- PostgreSQL
- Maven
- Lombok
- MapStruct
- Docker + docker-compose
- Springdoc OpenAPI (Swagger UI)

### Key Features

- JWT authentication (`/auth/login`) and role-based access (ADMIN, MANAGER, STAFF)
- Asset CRUD with categories, supplier, tags, assignment, and maintenance tracking
- Basic depreciation report (`/reports/assets/depreciation`)
- Global exception handling, validation, and pagination
- Sample seed data for local development (admin/manager/staff users and a few assets)

### Running Locally (without Docker)

1. Ensure PostgreSQL is running locally with:
   - DB name: `assetdb`
   - User: `asset_user`
   - Password: `asset_password`
   (Or adjust `src/main/resources/application.yml` accordingly.)

2. Build and run:

   ```bash
   mvn clean package
   mvn spring-boot:run
   ```

3. Open Swagger UI:

   - `http://localhost:8080/swagger-ui.html`

4. Sample credentials (from seed data):

   - Admin: `admin / admin123`
   - Manager: `manager / manager123`
   - Staff: `staff / staff123`

### Running with Docker / docker-compose

1. From the project root:

   ```bash
   docker-compose up --build
   ```

2. The app will be available at:

   - `http://localhost:8080/swagger-ui.html`

### Basic API Examples

- `POST /auth/login` – obtain JWT
- `POST /assets` – create asset (ADMIN or MANAGER)
- `GET /assets` – list assets (with pagination/filtering)
- `GET /assets/{id}` – get asset by id
- `PUT /assets/{id}` – update asset
- `DELETE /assets/{id}` – delete asset (ADMIN)
- `POST /assets/{id}/assign` – assign asset to employee
- `POST /maintenance` – log maintenance record
- `GET /reports/assets/depreciation` – depreciation report

### React Frontend (Optional)

A React admin dashboard can be added under a `frontend/` directory (e.g. using Vite or Create React App) that consumes the REST API above (JWT stored in memory/localStorage, tables for assets/maintenance, forms for CRUD).

