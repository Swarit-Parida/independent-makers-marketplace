# Independent Makers Marketplace — Lab 02 Starter

This is a starter scaffold based on the Spring Initializr ZIP you provided. It is **not the completed assignment**.

## Included
- Spring Boot Maven project and Maven wrapper
- Java 17
- Spring Web MVC, Spring Data JPA, PostgreSQL Driver, and Validation dependencies
- Required base package: `edu.sst.independentmakersmarketplace`
- Main class named `IndependentMakersMarketplaceApplication`
- Starter package structure and TODO class placeholders for entities, repositories, services, controllers, and DTOs
- PostgreSQL configuration using environment variables

## PostgreSQL setup

Create the database:

```sql
CREATE DATABASE independent_makers_marketplace;
```

Set your database credentials before running the app.

PowerShell example:

```powershell
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="your_postgres_password"
.\mvnw.cmd spring-boot:run
```

You can optionally override the JDBC URL with `DB_URL`.

## Run

From the project root:

```powershell
.\mvnw.cmd spring-boot:run
```

Run tests:

```powershell
.\mvnw.cmd test
```

## Lab 02 implementation checklist

- [ ] Implement `SellerProfile` and `Product` entities and their JPA relationship
- [ ] Implement both repositories and the required tag/owner queries
- [ ] Define the eight request/response DTOs
- [ ] Implement both services and DTO mapping
- [ ] Implement both REST controllers and all required endpoints
- [ ] Add validation and the specified HTTP status/error behavior
- [ ] Verify create/list/get/PUT/PATCH/search/owner lookup in Postman
- [ ] Confirm records persist after application restart

See the Lab 02 assignment PDF for the exact endpoint and repository requirements.
