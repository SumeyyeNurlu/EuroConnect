# EuroConnect - Wealth Management Platform

EuroConnect is an event-driven, microservices-based wealth management and core banking platform designed to support multi-currency financial operations compliant with international banking standards.

---

## Current Architecture Status (Week 1)

The infrastructure of the core payment engine is established. The platform currently operates on a robust monolithic architecture prepared for future microservices decomposition.

### Tech Stack
* **Backend:** Java 17 / Spring Boot 3.x
* **Database:** PostgreSQL 15
* **Containerization:** Docker & Docker Compose
* **Data Helper:** Lombok & Hibernate (JPA)

### Completed Features
* **Database Schema Design:** Implemented fully normalized database tables for `users`, `accounts`, and `transactions`.
* **Immutable Ledger Principle:** The `transactions` table is designed to be immutable (No `UPDATE` or `DELETE` operations allowed, ensuring strict financial auditing).
* **International Data Seeding:** Automated data initializer that seeds international test profiles (German `DE` IBAN with `EUR` currency and Turkish `TR` IBAN with `TRY` currency) upon system startup.

---

## 🛠️ Local Development Setup

To run the database infrastructure locally, follow these steps:

1. **Start PostgreSQL & PgAdmin via Docker:**
   Navigate to the root directory where `docker-compose.yml` is located and run:
   ```bash
   docker-compose up -d
