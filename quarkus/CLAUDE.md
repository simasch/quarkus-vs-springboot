# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Overview

This is a Quarkus 3.30.5 application using Java 21, part of a performance comparison project between Quarkus and Spring Boot. The application exposes a REST API for purchase orders with a PostgreSQL database backend.

## Build Commands

```bash
# Run in dev mode with live reload (uses Quarkus DevServices for PostgreSQL)
./mvnw quarkus:dev

# Build and run tests
./mvnw package

# Run a single test
./mvnw test -Dtest=ExampleResourceTest

# Build native executable
./mvnw package -Dnative

# Build native executable using container (no local GraalVM needed)
./mvnw package -Dnative -Dquarkus.native.container-build=true
```

## Architecture

### Tech Stack
- **Framework**: Quarkus with Jakarta REST (quarkus-rest)
- **Database**: PostgreSQL with Agroal connection pool
- **ORM**: jOOQ 3.20 (not Hibernate/Panache) with quarkus-jooq extension
- **Migrations**: Flyway
- **Testing**: JUnit 5 with RestAssured, Quarkus DevServices for test database

### Code Structure
- `api/` - REST controllers using Jakarta RS annotations
- `model/` - Java records for domain objects (PurchaseOrder, Customer, Product, OrderItem)
- `repository/` - jOOQ-based data access using DSLContext
- `db/` - Generated jOOQ code (from `ch.martinelli.performance.quarkus.db` package)

### jOOQ Code Generation
The build uses a Testcontainers-based code generation setup:
1. Groovy plugin starts a PostgreSQL Testcontainer
2. Flyway migrates the schema
3. jOOQ generates type-safe code from the database

Generated code goes to `target/generated-sources` under package `ch.martinelli.performance.quarkus.db`.

### Database Schema
Four main tables with foreign key relationships:
- `customer` - Customer data
- `product` - Product catalog
- `purchase_order` - Orders linked to customers
- `order_item` - Line items linking orders to products

### Key Patterns
- Constructor injection for CDI beans
- jOOQ multiset queries for nested object graphs (see `PurchaseOrderRepository.findAll`)
- Domain model uses Java records for immutability
