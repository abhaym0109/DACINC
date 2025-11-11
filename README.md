# DACINC Backend - Dealer & Vehicle Management System

A comprehensive Spring Boot application for managing dealers, vehicles, and payment processing with JWT authentication.

## Features

### Task 1: Dealer & Vehicle Management API
- ✅ CRUD operations for Dealers
- ✅ CRUD operations for Vehicles
- ✅ API to fetch vehicles belonging to PREMIUM dealers only
- ✅ PostgreSQL database with JPA/Hibernate
- ✅ Swagger/OpenAPI documentation

### Task 2: Payment Gateway Simulation
- ✅ Payment initiation endpoint
- ✅ Automatic status update from PENDING to SUCCESS after 5 seconds
- ✅ Support for UPI, Card, and NetBanking payment methods
- ✅ Payment transaction history

### Bonus Features
- ✅ JWT authentication for secure API access
- ✅ Global exception handling
- ✅ Request validation
- ✅ Swagger UI for API testing

## Technology Stack

- **Java 8** (OpenJDK 1.8)
- **Spring Boot 2.7.18**
- **Spring Data JPA**
- **PostgreSQL** (or H2 for testing)
- **Spring Security with JWT**
- **Swagger/OpenAPI** (springdoc-openapi 1.7.0)
- **Maven 3.6+**
- **H2 Database** (in-memory, for development/testing)

## Prerequisites

- **Java 8** or higher (Java 8 minimum required)
- **Maven 3.6+**
- **PostgreSQL 12+** (optional - H2 in-memory database is configured by default)
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## Setup Instructions

### 1. Database Setup

**Option A: Use H2 In-Memory Database (Default - No Setup Required)**

The application is configured to use H2 in-memory database by default. You can run the application immediately without any database setup. **Note:** Data will be lost when the application stops.

**Option B: Use PostgreSQL (Production)**

If you want to use PostgreSQL:

1. Create a PostgreSQL database:
```sql
CREATE DATABASE dacinc_db;
```

2. Update database credentials in `src/main/resources/application.properties`:
   - Uncomment the PostgreSQL configuration section
   - Comment out the H2 configuration section
   - Update username and password if needed

See `DATABASE_SETUP.md` for detailed PostgreSQL installation instructions.

### 2. Build and Run

```bash
# Navigate to project directory
cd DACINC

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 3. Access Swagger UI

Once the application is running, access Swagger UI at:
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs**: http://localhost:8080/api-docs

## API Endpoints

### Authentication

#### Login (Get JWT Token)
```
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}

Response:
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer"
}
```

**Note**: Use the token in subsequent requests as:
```
Authorization: Bearer <token>
```

### Dealer Management

#### Get All Dealers
```
GET /api/dealers
Authorization: Bearer <token>
```

#### Get Dealer by ID
```
GET /api/dealers/{id}
Authorization: Bearer <token>
```

#### Create Dealer
```
POST /api/dealers
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "ABC Motors",
  "email": "abc@motors.com",
  "subscriptionType": "PREMIUM"
}
```

#### Update Dealer
```
PUT /api/dealers/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "name": "ABC Motors Updated",
  "email": "abc@motors.com",
  "subscriptionType": "PREMIUM"
}
```

#### Delete Dealer
```
DELETE /api/dealers/{id}
Authorization: Bearer <token>
```

### Vehicle Management

#### Get All Vehicles
```
GET /api/vehicles
Authorization: Bearer <token>
```

#### Get Vehicle by ID
```
GET /api/vehicles/{id}
Authorization: Bearer <token>
```

#### Get Vehicles by Dealer ID
```
GET /api/vehicles/dealer/{dealerId}
Authorization: Bearer <token>
```

#### Get Vehicles from Premium Dealers
```
GET /api/vehicles/premium
Authorization: Bearer <token>
```

#### Create Vehicle
```
POST /api/vehicles
Authorization: Bearer <token>
Content-Type: application/json

{
  "dealerId": 1,
  "model": "Toyota Camry",
  "price": 25000.00,
  "status": "AVAILABLE"
}
```

#### Update Vehicle
```
PUT /api/vehicles/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  "dealerId": 1,
  "model": "Toyota Camry 2024",
  "price": 27000.00,
  "status": "SOLD"
}
```

#### Delete Vehicle
```
DELETE /api/vehicles/{id}
Authorization: Bearer <token>
```

### Payment Gateway

#### Initiate Payment
```
POST /api/payment/initiate
Authorization: Bearer <token>
Content-Type: application/json

{
  "dealerId": 1,
  "amount": 5000.00,
  "method": "UPI"
}
```

**Response** (Initial):
```json
{
  "id": 1,
  "dealerId": 1,
  "amount": 5000.00,
  "method": "UPI",
  "status": "PENDING",
  "transactionId": "550e8400-e29b-41d4-a716-446655440000",
  "createdAt": "2024-01-15T10:30:00",
  "updatedAt": null
}
```

**Note**: After 5 seconds, the status automatically updates to "SUCCESS". You can check the status by calling the get payment endpoint.

#### Get Payment by ID
```
GET /api/payment/{id}
Authorization: Bearer <token>
```

#### Get Payments by Dealer ID
```
GET /api/payment/dealer/{dealerId}
Authorization: Bearer <token>
```

#### Get All Payments
```
GET /api/payment
Authorization: Bearer <token>
```

## Database Schema

The application uses JPA/Hibernate with auto-ddl enabled. The schema is automatically created on startup. For reference, see `src/main/resources/schema.sql`.

### Tables

1. **dealers**
   - id (BIGSERIAL PRIMARY KEY)
   - name (VARCHAR)
   - email (VARCHAR, UNIQUE)
   - subscription_type (ENUM: BASIC, PREMIUM)

2. **vehicles**
   - id (BIGSERIAL PRIMARY KEY)
   - dealer_id (BIGINT, FK to dealers)
   - model (VARCHAR)
   - price (DECIMAL)
   - status (ENUM: AVAILABLE, SOLD)

3. **payments**
   - id (BIGSERIAL PRIMARY KEY)
   - dealer_id (BIGINT, FK to dealers)
   - amount (DECIMAL)
   - method (ENUM: UPI, CARD, NETBANKING)
   - status (ENUM: PENDING, SUCCESS, FAILED)
   - transaction_id (VARCHAR, UNIQUE)
   - created_at (TIMESTAMP)
   - updated_at (TIMESTAMP)

## Testing with Postman

### Step 1: Get JWT Token
1. Create a POST request to `http://localhost:8080/api/auth/login`
2. Body (raw JSON):
   ```json
   {
     "username": "admin",
     "password": "admin123"
   }
   ```
3. Copy the token from the response

### Step 2: Use Token in Requests
1. In Postman, go to the "Authorization" tab
2. Select "Bearer Token"
3. Paste the token
4. All subsequent requests will include the token automatically

### Sample Test Flow

1. **Create a Premium Dealer**:
   ```
   POST /api/dealers
   {
     "name": "Premium Auto",
     "email": "premium@auto.com",
     "subscriptionType": "PREMIUM"
   }
   ```

2. **Create a Vehicle for the Dealer**:
   ```
   POST /api/vehicles
   {
     "dealerId": 1,
     "model": "BMW X5",
     "price": 60000.00,
     "status": "AVAILABLE"
   }
   ```

3. **Get Vehicles from Premium Dealers**:
   ```
   GET /api/vehicles/premium
   ```

4. **Initiate Payment**:
   ```
   POST /api/payment/initiate
   {
     "dealerId": 1,
     "amount": 10000.00,
     "method": "CARD"
   }
   ```

5. **Check Payment Status** (after 5 seconds):
   ```
   GET /api/payment/1
   ```

## Project Structure

```
src/
├── main/
│   ├── java/com/dacinc/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # REST controllers
│   │   ├── dto/             # Data Transfer Objects
│   │   ├── entity/          # JPA entities
│   │   ├── exception/       # Exception handlers
│   │   ├── repository/      # JPA repositories
│   │   ├── security/        # Security configuration
│   │   ├── service/         # Business logic
│   │   └── util/            # Utility classes
│   └── resources/
│       ├── application.properties
│       └── schema.sql
└── test/
```

## Configuration

### JWT Configuration
JWT secret and expiration can be configured in `application.properties`:
```properties
jwt.secret=your-secret-key-here
jwt.expiration=86400000  # 24 hours in milliseconds
```

### Database Configuration
Update database connection details in `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/dacinc_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Error Handling

The application includes global exception handling:
- Validation errors return 400 Bad Request with field-specific messages
- Resource not found errors return 400 Bad Request
- Generic errors return 500 Internal Server Error

## Security

- All endpoints (except `/api/auth/**`) require JWT authentication
- JWT tokens expire after 24 hours (configurable)
- CORS is enabled for all origins (configure as needed for production)

## Future Enhancements

- User registration and role-based access control
- Payment gateway integration with real providers
- Email notifications for payment status updates
- Pagination and filtering for list endpoints
- Unit and integration tests
- Docker containerization

## License

This project is licensed under the Apache License 2.0.

## Support

For issues or questions, please contact the development team.
