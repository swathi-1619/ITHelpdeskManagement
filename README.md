# IT Helpdesk Management System

A Spring Boot REST API for managing IT support tickets. Users log in with JWT authentication and get access based on their role: **Employee**, **Engineer** or **Admin**.

## Tech stack
- Java 21, Spring Boot 4.1.2
- Spring Data JPA, MySQL
- JWT (jjwt 0.11.5) with a custom authentication filter
- Maven

## Roles and workflow

| Role | What they can do |
|------|------------------|
| Employee | Create tickets, view own tickets, notify admin when a ticket is resolved |
| Admin | View employees, engineers and tickets, assign tickets to engineers, close tickets |
| Engineer | View assigned tickets, update status, resolve tickets |

Ticket lifecycle:

`OPEN` -> (Admin assigns) `ASSIGNED` -> (Engineer) `IN_PROGRESS` -> (Engineer resolves) `RESOLVED` -> (Employee notifies admin) -> (Admin closes) `CLOSED`

## Setup

1. **Create the database.** Run the script in MySQL:
   ```bash
   mysql -u root -p < database/schema.sql
   ```
   It creates the `it_helpdesk_db` database, the `users` and `tickets` tables, and three test users.

2. **Add your local secrets.** Create `src/main/resources/application-local.properties` (it is ignored by Git):
   ```properties
   spring.datasource.password=YOUR_MYSQL_PASSWORD
   jwt.secret=ANY_RANDOM_STRING_OF_32_OR_MORE_CHARACTERS
   ```
   Alternatively, set the environment variables `DB_PASSWORD` and `JWT_SECRET`.

3. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
   The API runs at `http://localhost:8080`.

## API endpoints

Send the token from login as `Authorization: Bearer <token>` on every protected request.

| Method | Endpoint | Role | Description |
|--------|----------|------|-------------|
| POST | `/api/login` | Public | Log in and receive a JWT |
| POST | `/api/employee/tickets` | Employee | Create a ticket |
| GET | `/api/employee/tickets` | Employee | List own tickets |
| GET | `/api/employee/tickets/{ticketId}` | Employee | View one own ticket |
| PUT | `/api/employee/tickets/{ticketId}/notify-admin` | Employee | Notify admin that a resolved ticket is confirmed |
| GET | `/api/admin/employees` | Admin | List all employees |
| GET | `/api/admin/engineers` | Admin | List all engineers |
| GET | `/api/admin/tickets` | Admin | List all tickets |
| POST | `/api/admin/assign-ticket` | Admin | Assign an OPEN ticket to an engineer |
| GET | `/api/admin/notifications` | Admin | List resolved tickets the employee has notified about |
| PUT | `/api/admin/tickets/{ticketId}/close` | Admin | Close a resolved, notified ticket |
| GET | `/api/engineer/tickets` | Engineer | List assigned tickets |
| GET | `/api/engineer/tickets/{ticketId}` | Engineer | View one assigned ticket |
| PUT | `/api/engineer/tickets/{ticketId}/status` | Engineer | Update status (ASSIGNED -> IN_PROGRESS) |
| PUT | `/api/engineer/tickets/{ticketId}/resolve` | Engineer | Resolve an IN_PROGRESS ticket with a resolution text |

Example request bodies:

```json
// POST /api/login
{ "username": "employee1", "password": "employee123" }

// POST /api/employee/tickets
{ "title": "Laptop not starting", "description": "Black screen on boot", "category": "HARDWARE", "priority": "HIGH" }

// POST /api/admin/assign-ticket
{ "ticketId": 1, "engineerId": 2 }

// PUT /api/engineer/tickets/1/status
{ "status": "IN_PROGRESS" }

// PUT /api/engineer/tickets/1/resolve
{ "resolution": "Replaced faulty RAM module" }
```

Allowed values: category = `HARDWARE, SOFTWARE, NETWORK, EMAIL, ACCESS, OTHER`; priority = `LOW, MEDIUM, HIGH, CRITICAL`.

## Error responses

| Case | Status | Response |
|------|--------|----------|
| No token | 401 | `Please login first` |
| Invalid or expired token | 401 | `Invalid or Expired Token` |
| Wrong role for the endpoint | 403 | `Access Denied: <Role> Only` |
| Wrong password | 401 | `{"status":401,"message":"Invalid Password"}` |
| Business rule or validation error | 400 / 404 | `{"status":400,"message":"..."}` |

## Testing
The API was tested manually with Postman using 20 test cases grouped by feature (login, security, employee, admin, engineer, close workflow). Screenshots are in the `docs/` folder.

## Notes
- Passwords are stored and compared as plain text. This is fine for a learning project but should be replaced with hashed passwords (for example BCrypt) before real use.
