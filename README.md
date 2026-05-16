# Card Ordering Product Service

A Spring Boot microservice that returns eligible card products based on a customer's account type and bank brand.

## Prerequisites

- Java 17+
- Maven 3.8+

## Getting Started

### Build
```bash
mvn clean package
```

### Run
```bash
mvn spring-boot:run
```

The service starts on `http://localhost:8080`.

### Swagger UI
Visit [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) for the interactive API docs.

## API

### POST `/api/v1/card-products/eligible`

**Request Body:**
```json
{
  "accountType": "PREMIUM",
  "bankBrand": "FIRST_NATIONAL"
}
```

**Response:**
```json
{
  "accountType": "PREMIUM",
  "bankBrand": "FIRST_NATIONAL",
  "totalProducts": 2,
  "eligibleProducts": [
    {
      "productId": "PROD-001",
      "productName": "Standard Debit Card",
      "cardType": "DEBIT",
      "networkScheme": "VISA",
      "tier": "STANDARD",
      "annualFee": "FREE",
      "features": ["Contactless", "Online Shopping", "ATM Withdrawals"]
    }
  ]
}
```

## Supported Values

| Field         | Values                                                    |
|---------------|-----------------------------------------------------------|
| `accountType` | `STANDARD`, `PREMIUM`, `BUSINESS`, `STUDENT`             |
| `bankBrand`   | `FIRST_NATIONAL`, `METRO_BANK`, `CITY_TRUST`, `HERITAGE` |

## Configuration

Product data is loaded from `src/main/resources/data/products.json` at startup. To point to an external file:

```yaml
app:
  products:
    data-file: file:/path/to/your/products.json
```

## Running Tests
```bash
mvn test
```

## Project Structure
```
src/
├── main/
│   ├── java/com/bank/cardordering/
│   │   ├── CardOrderingServiceApplication.java
│   │   ├── config/
│   │   │   ├── OpenApiConfig.java
│   │   │   └── ProductDataConfig.java
│   │   ├── controller/
│   │   │   ├── CardProductController.java
│   │   │   └── GlobalExceptionHandler.java
│   │   ├── model/
│   │   │   ├── CardProduct.java
│   │   │   ├── ProductCatalog.java
│   │   │   ├── ProductRequest.java
│   │   │   ├── ProductResponse.java
│   │   │   └── ErrorResponse.java
│   │   └── service/
│   │       └── ProductService.java
│   └── resources/
│       ├── application.yml
│       └── data/
│           └── products.json
└── test/
    └── java/com/bank/cardordering/
        ├── ProductServiceTest.java
        └── CardProductControllerIntegrationTest.java
```
