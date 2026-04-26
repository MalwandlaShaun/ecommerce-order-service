# AI Usage Disclosure

AI tools were used during the development of this take-home assignment as a support tool for:
- brainstorming the initial solution structure
- generating boilerplate for some DTOs, controllers, services, and repository patterns
- refining validation and exception handling structure
- improving documentation and demo preparation
- troubleshooting a few build and environment issues during setup

## How AI was used
I used AI selectively to speed up repetitive parts of development and to sanity-check implementation ideas.  
The tool was mainly useful for scaffolding and reducing boilerplate, but I still reviewed, adapted, debugged, and validated the code myself against the assignment requirements.

## My reasoning and ownership
I made the final decisions around:
- choosing PostgreSQL instead of H2 to better reflect a realistic local environment
- using Flyway for schema creation and seed data
- using Spring Data JPA for standard persistence
- using explicit SQL via `NamedParameterJdbcTemplate` for the reporting endpoint
- keeping the order lifecycle intentionally simple with `PLACED` and `CANCELLED`
- applying transactional boundaries for order placement and cancellation
- structuring validation and consistent error responses

## Example prompts used
Examples of prompts I used include:
- "Help me model DTOs for product creation, order requests, and order responses in a Spring Boot ecommerce service."
- "Show a clean controller structure for product, order, and reporting endpoints in Spring Boot."
- "Suggest a service-layer approach for placing and cancelling orders with transactional stock updates."
- "Give an example of a repository method or SQL query to return top-selling products by quantity for a date range."
- "How should I structure a global exception handler for validation, not found, and business rule errors in Spring Boot?"
- "Help me update the project configuration to use PostgreSQL with Docker Compose instead of H2."
- "Help troubleshoot Maven build and Spring Boot configuration issues during local setup."
- "Help improve the README and video walkthrough so I can clearly explain design decisions and trade-offs."

## Reflection
AI was most useful for reducing repetitive setup and scaffolding work, but I still needed to:
- validate the design against the assignment requirements
- adapt generated examples to fit the project
- debug environment and configuration issues
- manually test the endpoints
- understand and explain the trade-offs in the final implementation