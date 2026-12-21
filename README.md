<<<<<<< HEAD
# Independent Makers Marketplace — Spring Boot Lab 02

A Spring Boot REST API for seller profiles and product listings. This repository implements the **Lab 02 brief**. It does not implement the separate final-project features such as carts, checkout, stock, authentication, or order tracking.

## Tech stack
- Java 17
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- PostgreSQL
- Jakarta Bean Validation
- Maven

## Project structure
```text
src/main/java/edu/sst/independentmakersmarketplace/
├── controller/
│   ├── SellerProfileController.java
│   └── ProductController.java
├── dto/
│   ├── SellerProfileCreateRequest.java
│   ├── SellerProfileReplaceRequest.java
│   ├── SellerProfilePatchRequest.java
│   ├── SellerProfileResponse.java
│   ├── ProductCreateRequest.java
│   ├── ProductReplaceRequest.java
│   ├── ProductPatchRequest.java
│   └── ProductResponse.java
├── entity/
│   ├── SellerProfile.java
│   └── Product.java
├── repository/
│   ├── SellerProfileRepository.java
│   └── ProductRepository.java
├── service/
│   ├── SellerProfileService.java
│   └── ProductService.java
└── IndependentMakersMarketplaceApplication.java
```

## Database setup

Create a PostgreSQL database:
=======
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
>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1

```sql
CREATE DATABASE independent_makers_marketplace;
```

<<<<<<< HEAD
Configure credentials using environment variables. Do not put your real password in `application.properties` or commit it.

PowerShell:
=======
Set your database credentials before running the app.

PowerShell example:

>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
```powershell
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="your_postgres_password"
.\mvnw.cmd spring-boot:run
```

<<<<<<< HEAD
Optional JDBC URL override:
```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/independent_makers_marketplace"
```

The default username is `postgres`. The default URL is `jdbc:postgresql://localhost:5432/independent_makers_marketplace`.

## Run the application

From the directory containing `pom.xml`:
=======
You can optionally override the JDBC URL with `DB_URL`.

## Run

From the project root:
>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1

```powershell
.\mvnw.cmd spring-boot:run
```

<<<<<<< HEAD
The API runs at `http://localhost:8080`.

## API endpoints

### Seller profiles — `/api/profiles`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/profiles` | Create seller profile |
| GET | `/api/profiles` | List profiles |
| GET | `/api/profiles/{id}` | Get profile |
| PUT | `/api/profiles/{id}` | Replace all editable fields |
| PATCH | `/api/profiles/{id}` | Update supplied fields |
| GET | `/api/profiles/search?tag=ceramics` | Search by complete tag, case-insensitive |

### Product listings — `/api/listings`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/listings` | Create listing |
| GET | `/api/listings` | List listings |
| GET | `/api/listings/{id}` | Get listing |
| PUT | `/api/listings/{id}` | Replace all editable fields |
| PATCH | `/api/listings/{id}` | Update supplied fields |
| GET | `/api/listings/search?tag=drinkware` | Search by complete tag, case-insensitive |
| GET | `/api/listings/by-owner/{ownerId}` | List listings belonging to an existing seller |

## Sample requests

Create a seller:
```json
{
  "shopName": "Clay Studio",
  "email": "clay@example.test",
  "description": "Makes ceramic kitchenware",
  "tags": ["ceramics"]
}
```

Create a product under seller ID 1:
```json
{
  "name": "Glazed tea mug",
  "description": "Handmade blue stoneware mug",
  "tags": ["drinkware"],
  "ownerId": 1
}
```

A Postman collection is included at:
`postman/Independent-Makers-Marketplace-Lab-02.postman_collection.json`

## DTO and update decisions
- Controllers accept request DTOs and return response DTOs; entities are not exposed by controller methods.
- Create and PUT requests require all editable fields.
- PATCH changes only fields whose JSON values are non-null. Explicit JSON `null` is treated as “not supplied” and leaves the stored value unchanged.
- For PATCH, a supplied blank string is rejected. A supplied empty tags array is rejected; use a non-empty array to replace tags.
- Seller email is normalized to lowercase and checked case-insensitively for conflicts.
- Product `ownerId` must reference an existing seller.
- Product response includes `ownerId` and `ownerShopName`.

## Persistence and repository queries
- `SellerProfile` has a one-to-many relationship with `Product`.
- `Product.owner` is a mandatory many-to-one relationship stored in `products.owner_id`.
- Tags are stored in separate JPA element-collection tables.
- Tag JPQL queries use bound parameters, match the entire tag without case sensitivity, and select distinct entities.
- `findByOwner_Id` retrieves products for a seller. The service first checks that the seller exists.

## HTTP behavior
- `201 Created` for POST requests.
- `200 OK` for successful GET, PUT, and PATCH requests.
- `400 Bad Request` for invalid request data.
- `404 Not Found` for missing profiles, products, or product owners.
- `409 Conflict` for duplicate seller contact emails.
- Empty list/search results return `[]`.

Spring MVC's standard validation error response is used for invalid DTOs. A global custom error handler is intentionally not added because the Lab 02 brief says it is outside the submission scope.

## Verification checklist
- [ ] Start PostgreSQL and create the database.
- [ ] Start the application.
- [ ] Create Clay Studio and note its generated ID.
- [ ] Create Glazed tea mug using that seller ID.
- [ ] Test list and retrieve for both resources.
- [ ] Test PUT and PATCH; confirm PATCH preserves fields not supplied.
- [ ] Search using mixed-case tags, e.g. `CeRaMiCs`.
- [ ] Confirm no-match searches return `[]`.
- [ ] Test invalid input and missing IDs.
- [ ] Test duplicate seller email (expect 409).
- [ ] Test existing and unknown owner lookups.
- [ ] Restart the app and confirm records remain in PostgreSQL.

## GitHub update commands

After making changes:
```bash
git add .
git commit -m "Describe the change"
git push
```
=======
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
>>>>>>> 1923d8ae205f331d96a7c58b1b06bbe0dd9c66a1
