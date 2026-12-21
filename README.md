# Independent Makers Marketplace — Spring Boot Lab 02

A Spring Boot REST API for seller profiles and product listings. This project implements the Lab 02 assignment requirements.

## Tech Stack

- Java 17
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA / Hibernate
- PostgreSQL
- Jakarta Bean Validation
- Maven

## Project Structure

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

## Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE independent_makers_marketplace;
```

Configure database credentials using environment variables. Do not commit your actual database password.

PowerShell:

```powershell
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="your_postgres_password"
```

Optional JDBC URL:

```powershell
$env:DB_URL="jdbc:postgresql://localhost:5432/independent_makers_marketplace"
```

## Running the Application

From the project root directory:

```powershell
.\mvnw.cmd spring-boot:run
```

The API runs at:

`http://localhost:8080`

## API Endpoints

### Seller Profiles — `/api/profiles`

| Method | Endpoint                            | Purpose                  |
| ------ | ----------------------------------- | ------------------------ |
| POST   | `/api/profiles`                     | Create seller profile    |
| GET    | `/api/profiles`                     | List all profiles        |
| GET    | `/api/profiles/{id}`                | Get profile by ID        |
| PUT    | `/api/profiles/{id}`                | Replace profile          |
| PATCH  | `/api/profiles/{id}`                | Partially update profile |
| GET    | `/api/profiles/search?tag=ceramics` | Search profiles by tag   |

### Product Listings — `/api/listings`

| Method | Endpoint                             | Purpose                  |
| ------ | ------------------------------------ | ------------------------ |
| POST   | `/api/listings`                      | Create product listing   |
| GET    | `/api/listings`                      | List all products        |
| GET    | `/api/listings/{id}`                 | Get product by ID        |
| PUT    | `/api/listings/{id}`                 | Replace product          |
| PATCH  | `/api/listings/{id}`                 | Partially update product |
| GET    | `/api/listings/search?tag=drinkware` | Search products by tag   |
| GET    | `/api/listings/by-owner/{ownerId}`   | Find products by seller  |

## Sample Requests

### Create Seller Profile

```json
{
  "shopName": "Clay Studio",
  "email": "clay@example.test",
  "description": "Makes ceramic kitchenware",
  "tags": ["ceramics"]
}
```

### Create Product

```json
{
  "name": "Glazed tea mug",
  "description": "Handmade blue stoneware mug",
  "tags": ["drinkware"],
  "ownerId": 1
}
```

Replace `ownerId` with an existing seller ID.

## Implementation Details

- Separate Create, Replace, Patch and Response DTOs are used.
- Controllers return response DTOs rather than exposing JPA entities.
- SellerProfile and Product have a one-to-many / many-to-one relationship.
- Product ownership is mandatory.
- Tags are stored using JPA element collections.
- Seller email addresses are normalized and checked for duplicates.
- Product listings must reference an existing seller.
- PATCH updates only the fields supplied in the request.
- Repository queries support tag-based searching and seller-based product lookup.

## HTTP Status Codes

| Status          | Meaning                                |
| --------------- | -------------------------------------- |
| 200 OK          | Successful GET, PUT or PATCH           |
| 201 Created     | Successfully created resource          |
| 400 Bad Request | Invalid request data                   |
| 404 Not Found   | Requested resource or seller not found |
| 409 Conflict    | Duplicate seller contact email         |

Empty search results return an empty JSON array.

## Postman Testing

A Postman collection is included in:

`postman/Independent-Makers-Marketplace-Lab-02.postman_collection.json`

It contains requests for seller profile and product CRUD operations, tag searches and owner-based product retrieval.

## Verification Checklist

- [x] Spring Boot application starts successfully.
- [x] PostgreSQL connection established.
- [x] Seller and Product entities implemented.
- [x] JPA relationship implemented.
- [x] Repositories and custom queries implemented.
- [x] Request and response DTOs implemented.
- [x] Service and controller layers implemented.
- [x] Postman requests executed successfully.
- [x] Final repository and commit hash submitted.

## GitHub Updates

To push future changes:

```bash
git add .
git commit -m "Describe your changes"
git push
```
