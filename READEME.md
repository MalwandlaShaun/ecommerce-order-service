# Ecommerce Order Service

A Spring Boot REST service for product catalogue browsing, order placement/cancellation with stock adjustments, and reporting.

## Tech Stack

- Java 17
- Spring Boot 3
- Spring MVC
- Spring Data JPA
- PostgreSQL
- Flyway
- Docker Compose
- JdbcTemplate for reporting SQL
- OpenAPI / Swagger UI
- JUnit 5

## Run with Docker PostgreSQL

### 1. Start PostgreSQL
```bash
docker compose up -d
```

### 2. Run the application
```bash
mvn spring-boot:run
```

Application will start on:
- API: `http://localhost:8080`
- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Database Configuration

Default PostgreSQL settings from `docker-compose.yml`:
- database: `ecommerce_db`
- username: `ecommerce_user`
- password: `ecommerce_pass`
- port: `5432`

You can override using environment variables:
```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=ecommerce_db
export DB_USERNAME=ecommerce_user
export DB_PASSWORD=ecommerce_pass
export SERVER_PORT=8080
```

## Seed Data

Flyway seeds the following products automatically:
- Apples 1kg
- Milk 2L
- Brown Bread
- Coffee 250g
- Dishwashing Liquid

## Example API Calls

### Create Product
```bash
curl -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Laptop Sleeve",
    "category": "Accessories",
    "price": 299.99,
    "stockQuantity": 25
  }'
```

### List Products
```bash
curl "http://localhost:8080/api/products?page=0&size=10&sort=name,asc"
```

### Filter Products
```bash
curl "http://localhost:8080/api/products?category=Groceries&page=0&size=10"
```

### Get Product by ID
```bash
curl "http://localhost:8080/api/products/1"
```

### Place Order
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{
    "items": [
      { "productId": 1, "quantity": 2 },
      { "productId": 2, "quantity": 1 }
    ]
  }'
```

### Get Order
```bash
curl "http://localhost:8080/api/orders/1"
```

### Cancel Order
```bash
curl -X POST http://localhost:8080/api/orders/1/cancel
```

### Top-Selling Products Report
```bash
curl "http://localhost:8080/api/reports/top-selling-products?startDate=2026-01-01&endDate=2026-12-31&limit=5"
```

## Run Tests
```bash
mvn test
```

## Stop Docker
```bash
docker compose down
```

To remove the database volume too:
```bash
docker compose down -v
```