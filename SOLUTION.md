# Solution Design and Trade-offs

## Overview

This service implements a simplified ecommerce flow:
- create and browse products
- place orders with stock validation and stock reduction
- cancel orders and restore stock
- retrieve orders with totals
- report top-selling products by date range

## Core Domain Model

### Product
Represents a sellable catalogue item with:
- name
- category
- price
- stock quantity

### PurchaseOrder
Represents a placed or cancelled order with:
- status
- total amount
- timestamps

### OrderItem
Represents a line item in an order and stores:
- product reference
- quantity
- unit price at the time of purchase
- line total

Storing `unitPrice` and `lineTotal` on the order item preserves pricing history even if product prices change later.

## Persistence Approach

I used:
- Spring Data JPA for standard CRUD and aggregate persistence
- Flyway for schema migration and seed data
- NamedParameterJdbcTemplate for the reporting query

This balances developer productivity with explicit SQL where the assignment asked to demonstrate SQL proficiency.

## Transactions and Consistency

The order placement and cancellation flows are marked with `@Transactional`.

### Order placement
Within a single transaction:
1. validate all products exist
2. aggregate duplicate product lines
3. check stock
4. reduce stock
5. persist order and items

If any validation fails, the whole transaction rolls back.

### Order cancellation
Within a single transaction:
1. load order with items
2. reject if already cancelled
3. restore product stock
4. mark order cancelled

This ensures stock and order state stay consistent.

## Reporting Query

The top-selling products report is implemented with explicit SQL joining:
- `orders`
- `order_items`
- `products`

It filters by:
- `PLACED` orders only
- date range
- configurable limit

This was deliberately implemented outside JPA to clearly demonstrate SQL capability.

## Validation and Error Handling

Validation uses Jakarta Bean Validation:
- required fields
- positive quantities
- non-negative price and stock
- non-empty order items

Errors are returned in a consistent JSON structure via `@RestControllerAdvice`.

## Filtering, Pagination, and Sorting

Product listing supports:
- pagination via `page` and `size`
- sorting using Spring `Pageable`
- optional filtering by:
    - name contains
    - category exact match

I used JPA Specifications to keep filtering clean and extensible.

## Infrastructure / Local Run

I used PostgreSQL rather than an in-memory database to better mirror a real production setup.

For local developer experience, I added:
- Docker Compose for quickly starting PostgreSQL
- environment-variable based Spring datasource configuration
- Flyway migrations for schema creation and seed data

This gives a straightforward local run path while also showing familiarity with containerized development workflows.

## Trade-offs

### Chosen trade-offs
- PostgreSQL was chosen to better reflect a realistic backend service.
- Authentication was omitted because it was optional.
- Concurrency handling is basic and suitable for the assignment scope.

### Not implemented
- optimistic locking with `@Version`
- security for admin-only write endpoints
- Dockerized application container
- CI pipeline
- richer order lifecycle beyond `PLACED` and `CANCELLED`

## Possible Improvements

If extended further, I would add:
- optimistic locking for stronger stock concurrency control
- Testcontainers for PostgreSQL-backed automated tests
- Spring Security for admin/order write protection
- OpenAPI annotations for richer API docs
- Docker Compose support for the app container as well
- more test coverage around controller validation and reporting