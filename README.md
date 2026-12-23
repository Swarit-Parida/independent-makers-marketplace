# Independent Makers Marketplace — Spring Boot Lab 03

A Spring Boot REST API for managing seller profiles and product listings. This project extends the Lab 02 implementation with pagination, improved request validation, custom exceptions, and centralized exception handling.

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
│   ├── ProductResponse.java
│   ├── ErrorResponse.java
│   ├── ProductPageResponse.java
│   └── SellerProfilePageResponse.java
├── entity/
│   ├── SellerProfile.java
│   └── Product.java
├── repository/
│   ├── SellerProfileRepository.java
│   └── ProductRepository.java
├── service/
│   ├── SellerProfileService.java
│   └── ProductService.java
├── exception/
│   ├── DuplicateSellerProfileEmailException.java
│   ├── GlobalExceptionHandler.java
│   ├── InvalidRequestException.java
│   ├── ProductNotFoundException.java
│   └── SellerProfileNotFoundException.java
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

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/profiles` | Create seller profile |
| GET | `/api/profiles` | Retrieve seller profiles with pagination |
| GET | `/api/profiles/{id}` | Get profile by ID |
| PUT | `/api/profiles/{id}` | Replace profile |
| PATCH | `/api/profiles/{id}` | Partially update profile |
| GET | `/api/profiles/search?tag=ceramics` | Search profiles by tag |

### Product Listings — `/api/listings`

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/listings` | Create product listing |
| GET | `/api/listings` | Retrieve products with pagination |
| GET | `/api/listings/{id}` | Get product by ID |
| PUT | `/api/listings/{id}` | Replace product |
| PATCH | `/api/listings/{id}` | Partially update product |
| GET | `/api/listings/search?tag=drinkware` | Search products by tag |
| GET | `/api/listings/by-owner/{ownerId}` | Find products by seller |

## Lab 03 Enhancements

### 1. Pagination

- Added pagination support for retrieving seller profiles and product listings.
- Paginated responses use dedicated response DTOs.
- Helps retrieve records in manageable pages instead of returning all records at once.

### 2. Request Validation

- Added request validation to ensure incoming data meets the defined constraints.
- Invalid request data is handled through structured error responses.

### 3. Custom Exceptions

Dedicated exceptions are used for application-specific error scenarios, including:

- Seller profile not found.
- Product not found.
- Duplicate seller profile email.
- Invalid requests.

### 4. Global Exception Handling

- Centralized exception handling using `GlobalExceptionHandler`.
- Provides consistent error response structures.
- Handles validation errors and application-specific exceptions.
- Uses an `ErrorResponse` DTO to return structured error information.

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
- Pagination is supported through dedicated page response DTOs.
- Custom exceptions and centralized exception handling provide consistent error responses.

## HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 OK | Successful GET, PUT or PATCH |
| 201 Created | Successfully created resource |
| 400 Bad Request | Invalid request data or validation failure |
| 404 Not Found | Requested resource or seller not found |
| 409 Conflict | Duplicate seller contact email |

## Postman Testing

A Postman collection is included in the `postman/` directory.

It contains requests for seller profile and product operations, including CRUD operations, searches, pagination and error-handling scenarios.

## Running Tests

Execute the test suite using Maven:

```powershell
.\mvnw.cmd test
```

## Verification Checklist

- [x] Spring Boot application starts successfully.
- [x] PostgreSQL connection established.
- [x] Seller and Product entities implemented.
- [x] JPA relationship implemented.
- [x] Repositories and custom queries implemented.
- [x] Request and response DTOs implemented.
- [x] Service and controller layers implemented.
- [x] Pagination implemented.
- [x] Request validation implemented.
- [x] Custom exceptions implemented.
- [x] Global exception handling implemented.
- [x] Postman requests tested.
- [x] Maven tests executed successfully.

## GitHub Branches

- `main` — Lab 02 submission.
- `lab-03` — Lab 03 implementation.

## Git Commands

To push future changes:

```bash
git add .
git commit -m "Describe your changes"
git push
```
