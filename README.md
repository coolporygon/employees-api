## Database Configuration
Set your MySQL password via environment variable before running :
Para empezar uno debe configurar su contraseña de MySql mediante variable de entorno antes de correr el sistema
```bash
export DB_PASSWORD=user_mysql_password
mvn spring-boot:run
```

## API Endpoints

| Method | Endpoint | Description | Request Body / Params | Success Status |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/employees` | List all registered employees | None | `200 OK` |
| `GET` | `/employees/{id}` | Retrieve employee details by ID | Path: `id` (Long) | `200 OK` |
| `POST` | `/employees` | Insert one or multiple employees | JSON Array of `Empleado` | `201 Created` |
| `PUT` | `/employees` | Partially or fully update 1 to N employees | JSON Array of `Empleado` (with `id`) | `200 OK` |
| `DELETE` | `/employees/{id}` | Delete an employee by ID | Path: `id` (Long) | `204 No Content` |
| `GET` | `/employees/search` | Search employees by partial name match | Query: `name` (String) | `200 OK` |

## API Documentation
* **Interactive Swagger UI (when running):** `http://localhost:8080/swagger-ui.html`
* **OpenAPI Specification:** [`api-docs.yaml`](api-docs.yaml)

