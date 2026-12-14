# Product Management System

A RESTful backend built with **Spring Boot** for managing products across three user roles: **Admin**, **Vendor**, and **Customer**. Vendors manage their own product catalogs, admins manage vendor accounts and oversee all products, while products can be browsed publicly. User registration and updates trigger email notifications.

---

## Features

- 🔐 **Role-based access control** — `ADMIN`, `VENDOR`, and `CUSTOMER` roles
- 🔑 **HTTP Basic authentication** with stateless sessions
- 🔒 **BCrypt password hashing**
- 📦 **Product management** — vendors can create, read, update, and delete their own products
- 👥 **Vendor management** — admins can create, list, update, and delete vendor accounts
- 🌐 **Public product catalog** — browse products without authentication
- ✉️ **Email notifications** on registration and account updates (Gmail SMTP)
- ✅ **Bean Validation** for request payloads
- 🧱 **DTO-based API responses** — passwords and internal relations are never exposed
- 🗄️ **MySQL persistence** via Spring Data JPA / Hibernate

### Recent Updates

- Added dedicated authentication endpoints: `POST /api/auth/register` and `POST /api/auth/login`
- Introduced request/response DTOs with Bean Validation instead of exposing entities directly
- Added registration and account-update email notifications via Gmail SMTP
- Enforced role-based URL rules for admin and vendor endpoints
- Added vendor ownership checks so vendors can only modify their own products
- Added vendor product listing and admin product overview endpoints
- Externalized database and mail credentials into environment variables / a gitignored local file

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 25 |
| Framework | Spring Boot 4.2.0 |
| Web | Spring Web MVC |
| Security | Spring Security (HTTP Basic, BCrypt) |
| Persistence | Spring Data JPA / Hibernate |
| Database | MySQL |
| Email | Spring Mail (Gmail SMTP) |
| Validation | Jakarta Bean Validation |
| Boilerplate | Lombok |
| Build | Maven (with wrapper) |

---

## Architecture

The project follows a standard layered architecture:

```
HTTP Request
     │
     ▼
┌──────────────┐     ┌──────────────┐     ┌──────────────┐     ┌──────────┐
│  Controller  │ ──▶ │   Service    │ ──▶ │  Repository  │ ──▶ │  MySQL   │
└──────────────┘     └──────────────┘     └──────────────┘     └──────────┘
     │                                                               ▲
     ▼                                                               │
   DTOs ◀──────────────────── Entity mapping ────────────────────────┘
```

- **Controllers** expose REST endpoints and handle authorization boundaries.
- **Services** contain business logic (password hashing, email sending, ownership checks).
- **Repositories** are Spring Data JPA interfaces.
- **DTOs** decouple the API contract from the database entities.
- **SecurityConfig** defines URL rules and the authentication provider.

### Project Structure

```
ProductManagementSystem/
├── src/
│   ├── main/
│   │   ├── java/com/company/
│   │   │   ├── ProductManagementSystemApplication.java
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java          # HTTP Basic + role rules
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java          # register / login
│   │   │   │   ├── PublicController.java        # public product browsing
│   │   │   │   ├── VendorController.java        # vendor product CRUD
│   │   │   │   └── AdminController.java         # vendor management
│   │   │   ├── dto/                             # request / response models
│   │   │   ├── entity/
│   │   │   │   ├── Users.java
│   │   │   │   └── Products.java
│   │   │   ├── model/
│   │   │   │   └── UserPrinciple.java           # Spring Security UserDetails
│   │   │   ├── repository/
│   │   │   │   ├── UsersRepository.java
│   │   │   │   └── ProductsRepository.java
│   │   │   └── service/
│   │   │       ├── UsersService.java
│   │   │       ├── ProductsService.java
│   │   │       ├── MailService.java
│   │   │       └── MyUserDetailsService.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── application-local.properties   # local secrets (gitignored)
│   └── test/
│       └── java/com/company/ProductManagementSystemApplicationTests.java
├── pom.xml
├── mvnw
└── mvnw.cmd
```

---

## Getting Started

### Prerequisites

- **JDK 25** or newer
- **MySQL 8+** running locally
- No local Maven install required — the Maven wrapper (`mvnw`) is included

### 1. Clone the repository

```bash
git clone https://github.com/Shujju5583X/ProductManagementSystem.git
cd ProductManagementSystem
```

### 2. Create the database

```sql
CREATE DATABASE login_db;
```

Hibernate will create/update the tables automatically (`ddl-auto=update`).

### 3. Configure the application

`src/main/resources/application.properties` reads credentials from environment variables and optionally imports a local override file:

```properties
spring.application.name=ProductManagementSystem
server.port=7671

# Optional local overrides (gitignored)
spring.config.import=optional:classpath:application-local.properties

spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/login_db}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

spring.mail.host=${MAIL_HOST:smtp.gmail.com}
spring.mail.port=${MAIL_PORT:587}
spring.mail.username=${MAIL_USERNAME:}
spring.mail.password=${MAIL_PASSWORD:}
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required=true
spring.mail.properties.mail.smtp.ssl.trust=smtp.gmail.com
spring.mail.properties.mail.smtp.ssl.protocols=TLSv1.2
```

**Option 1 — environment variables**

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_database_password
export MAIL_USERNAME=your_email@gmail.com
export MAIL_PASSWORD=your_gmail_app_password
```

**Option 2 — local override file (recommended for development)**

Create `src/main/resources/application-local.properties` (already ignored by Git):

```properties
spring.datasource.password=your_database_password
spring.mail.username=your_email@gmail.com
spring.mail.password=your_gmail_app_password
```

> **Note:** For Gmail, the password must be a **Google App Password**, not your regular account password (enable 2-Step Verification first).

### 4. Run the application

```bash
./mvnw spring-boot:run
```

On Windows:

```bat
mvnw.cmd spring-boot:run
```

The API starts at **http://localhost:7671**.

### 5. Build an executable JAR

```bash
./mvnw clean package
java -jar target/ProductManagementSystem-0.0.1-SNAPSHOT.jar
```

---

## Authentication & Roles

The API is **stateless** and uses **HTTP Basic authentication**. There are no sessions and no tokens: protected endpoints expect an `Authorization` header containing the Base64-encoded `username:password`.

| Role | How it is created | Access |
|---|---|---|
| `CUSTOMER` | Self-registration via `POST /api/auth/register` | Authenticated endpoints only |
| `VENDOR` | Created by an `ADMIN` via `POST /api/admin/vendors` | `/api/vendor/**` |
| `ADMIN` | Must be promoted directly in the database (see below) | `/api/admin/**` |

### Bootstrapping the first admin

Registration always creates a `CUSTOMER`. To create an admin, register a user and then update the role in MySQL:

```sql
UPDATE users SET role = 'ADMIN' WHERE username = 'your_username';
```

The stored password is already BCrypt-hashed, so the account works immediately.

---

## API Reference

**Base URL:** `http://localhost:7671`

### Authentication — `/api/auth` (public)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/auth/register` | Register a new customer account |
| `POST` | `/api/auth/login` | Validate credentials and return the user profile |

> `/api/auth/login` verifies the username and password and returns user details. It does **not** issue a token — use HTTP Basic on subsequent requests.

**Register request body**

```json
{
  "username": "johndoe",
  "password": "secret123",
  "email": "john@example.com"
}
```

**Login request body**

```json
{
  "username": "johndoe",
  "password": "secret123"
}
```

**User response**

```json
{
  "user_id": 1,
  "username": "johndoe",
  "email": "john@example.com",
  "role": "CUSTOMER"
}
```

### Public — `/api` (no authentication)

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/products` | List all products |
| `GET` | `/api/products/{id}` | Get a single product by ID |

**Product response**

```json
{
  "id": 1,
  "name": "Wireless Mouse",
  "description": "Ergonomic 2.4 GHz wireless mouse",
  "price": 29.99,
  "quantity": 150,
  "vendorName": "vendor1"
}
```

### Vendor — `/api/vendor/products` (role `VENDOR`)

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/vendor/products` | List the authenticated vendor's products |
| `POST` | `/api/vendor/products` | Add a product to the vendor's catalog |
| `PUT` | `/api/vendor/products/{id}` | Update one of the vendor's own products |
| `DELETE` | `/api/vendor/products/{id}` | Delete one of the vendor's own products |

**Product request body**

```json
{
  "name": "Wireless Mouse",
  "description": "Ergonomic 2.4 GHz wireless mouse",
  "price": 29.99,
  "quantity": 150
}
```

Vendors can only modify products they own; attempts to change another vendor's product return `403 Forbidden`.

### Admin — `/api/admin` (role `ADMIN`)

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/admin/vendors` | Create a vendor account |
| `GET` | `/api/admin/vendors` | List all vendor accounts |
| `PUT` | `/api/admin/vendors/{id}` | Update a vendor account |
| `DELETE` | `/api/admin/vendors/{id}` | Delete a vendor account |
| `GET` | `/api/admin/products` | List all products in the system |

**Vendor request body**

```json
{
  "username": "vendor1",
  "password": "vendorpass",
  "email": "vendor1@example.com"
}
```

### Status codes

| Code | Meaning |
|---|---|
| `200 OK` | Request succeeded |
| `401 Unauthorized` | Missing or invalid credentials |
| `403 Forbidden` | Authenticated but lacking the required role/ownership |
| `404 Not Found` | Requested product does not exist |
| `400 Bad Request` | Validation failed (invalid or missing fields) |

---

## Example Requests

Register a customer:

```bash
curl -X POST http://localhost:7671/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"johndoe","password":"secret123","email":"john@example.com"}'
```

Login:

```bash
curl -X POST http://localhost:7671/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"johndoe","password":"secret123"}'
```

Browse products publicly:

```bash
curl http://localhost:7671/api/products
```

Create a vendor (admin credentials):

```bash
curl -u admin:adminpass -X POST http://localhost:7671/api/admin/vendors \
  -H "Content-Type: application/json" \
  -d '{"username":"vendor1","password":"vendorpass","email":"vendor1@example.com"}'
```

Add a product (vendor credentials):

```bash
curl -u vendor1:vendorpass -X POST http://localhost:7671/api/vendor/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Wireless Mouse","description":"Ergonomic 2.4 GHz wireless mouse","price":29.99,"quantity":150}'
```

---

## Data Model

```
┌────────────────────┐          ┌────────────────────────────┐
│       Users        │          │          Products          │
├────────────────────┤          ├────────────────────────────┤
│ user_id (PK)       │ 1      * │ id (PK)                    │
│ username           │──────────│ name                       │
│ password (BCrypt)  │          │ description                │
│ email              │          │ price                      │
│ role               │          │ quantity                   │
└────────────────────┘          │ user_id (FK → Users)       │
                                └────────────────────────────┘
```

A user can own many products; each product belongs to one vendor. Product responses expose the vendor's username as `vendorName`.

---

## Validation Rules

| Field | Rule |
|---|---|
| `username` | Required, 3–30 characters |
| `password` | Required |
| `email` | Required, valid email address |
| `name` (product) | Required, non-blank |
| `description` (product) | Required, non-blank |
| `price` | Must be greater than `0` |
| `quantity` | Must be zero or greater |

Invalid requests return `400 Bad Request` with details.

---

## Email Notifications

`MailService` sends a plain-text email whenever:

- a user registers (customer self-registration or admin-created vendor), and
- a vendor account is updated.

Configure SMTP through the `spring.mail.*` properties shown above. Emails are sent synchronously during registration and vendor updates, so those requests fail if the mail server rejects the credentials. For local development, use a valid Gmail App Password or point `spring.mail.*` at a test SMTP server such as MailHog.

---

## Testing

```bash
./mvnw test
```

The test suite currently contains a Spring context-load test. Since the application boots the full context, a running MySQL instance and valid datasource credentials are required.

---

## Security Notes

- Passwords are hashed with **BCrypt** before being stored; plain-text passwords are never persisted or returned.
- Response DTOs intentionally omit passwords and internal entity relationships.
- CSRF protection is disabled because the API is stateless and does not use cookies.
- **Never commit real database or email credentials.** The committed config uses environment variables; keep local secrets in `application-local.properties` (gitignored) or a secrets manager, and rotate any credentials that have been exposed.
- Serve the API over HTTPS in production; HTTP Basic sends credentials with every request.
- For production use, consider token-based authentication (e.g., JWT), rate limiting, and a narrowly scoped database user.

---

## Repository

[https://github.com/Shujju5583X/ProductManagementSystem](https://github.com/Shujju5583X/ProductManagementSystem)
