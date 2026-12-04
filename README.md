# 🍃 Enterprise Cloud Non-Relational Databases Implementation

[![Java Support](https://img.shields.io/badge/Java-25-blue.svg?style=for-the-badge&logo=java)](#)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.2.0-brightgreen.svg?style=for-the-badge&logo=spring)](#)
[![MongoDB](https://img.shields.io/badge/MongoDB-Non--Relational_DB-47A248.svg?style=for-the-badge&logo=mongodb)](#)
[![Maven Build](https://img.shields.io/badge/Maven-Build-orange.svg?style=for-the-badge&logo=apachemaven)](#)

> A production-grade Spring Boot REST API engineered for customer management using document persistence. Currently configured for **local MongoDB storage**, this repository serves as the baseline for a structural migration to a **managed cloud NoSQL database service**.

---

## 📖 Architectural Context

This project is part of the **Enterprise Cloud Application (ECA)** module in the **Higher Diploma in Software Engineering (HDSE)** program at the **Institute of Software Engineering (IJSE)**. It demonstrates how stateless application services decouple persistence layers and transition from local document datastores to cloud-hosted NoSQL infrastructure.

## 🎯 Migration Objective

In its current state, the application persists JSON/BSON documents directly to a local MongoDB instance.

**The Engineering Task:** Clone this repository and configure the data access layer to integrate a managed cloud non-relational database service (e.g., **MongoDB Atlas, AWS DocumentDB, or Azure Cosmos DB for MongoDB**) without modifying the exposed Spring Data REST contracts.

---

## ⚙️ Technology Stack

* **Runtime Environment:** Java 25
* **Application Framework:** Spring Boot 4.2.0
* **Data Access & ODM:** Spring Data MongoDB
* **Hypermedia REST Layer:** Spring Data REST (HATEOAS)
* **Build Automation:** Apache Maven
* **Boilerplate Reduction:** Lombok
* **Current State:** Local MongoDB Instance (Pre-Migration)
* **Target State:** Managed Cloud NoSQL Database (DBaaS)

---

## 🔌 API Interface Specification (Spring Data REST)

Spring Data REST automatically exposes the `Customer` MongoDB repository as HAL/HATEOAS-compliant REST endpoints:

| HTTP Method | Endpoint URI | Operation | Payload Type |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/v1/customers` | Fetch paginated list of customers | None |
| `GET` | `/api/v1/customers/{id}` | Fetch single customer by ID | Path Variable |
| `POST` | `/api/v1/customers` | Create a new customer document | `application/json` |
| `PATCH` / `PUT` | `/api/v1/customers/{id}` | Update an existing customer document | `application/json` |
| `DELETE` | `/api/v1/customers/{id}` | Purge specific customer record | Path Variable |

### Sample Request Body (`POST` / `PATCH`)

```json
{
  "name": "John Doe",
  "address": "123 Main Street, Colombo"
}
```

---

## 🚀 Initialization & Execution

**1. Start a local MongoDB instance (via Docker):**
```bash
docker run -d --name mongo -p 27017:27017 mongo:latest
```

**2. Clone and resolve dependencies:**
```bash
git clone https://github.com/ijse-eca-hdse-73-74/cloud-non-relational-databases-implementation.git
cd cloud-non-relational-databases-implementation
./mvnw clean install
```

**3. Configure database connection in `src/main/resources/application.properties`:**
```yaml
spring:
  mongodb:
    host: localhost
    port: 27017
    database: eca_db
#    username: <your-username>
#    password: <your-password>
    authentication-database: admin
```

**4. Boot the embedded Tomcat server:**
```bash
./mvnw spring-boot:run
```

---

## 🧪 Quality Assurance & Testing

Endpoint validation must be conducted using standard REST clients (`curl`, Postman, or HTTPie). Ensure HTTP headers specify `Content-Type: application/json` during write transmissions (`POST`, `PUT`, `PATCH`), and inspect persisted documents via MongoDB Compass or `mongosh`.

View and import the pre-configured Postman collection:

[![Run in Postman](https://run.pstmn.io/button.svg)](https://documenter.getpostman.com/view/34588088/2sBYPwZY5E)

---

**Lead Architect:** Shamodha Sahan | Enterprise Cloud Architecture