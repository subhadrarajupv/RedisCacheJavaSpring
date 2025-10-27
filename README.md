# Redis Cache Java Spring Example

## Project Overview
This project demonstrates the use of Java and Spring Boot to build a high-performance application leveraging Redis as a caching layer and an in-memory database (H2). The application simulates a business scenario of managing a product catalog with thousands of products. The Redis cache is used to optimize the performance of frequently accessed data.

## Features
- **Product Catalog Management**: CRUD operations for products.
- **Redis Cache Integration**: Caching frequently accessed product data to improve performance.
- **In-Memory Database**: H2 database for storing product data.
- **Efficient Data Handling**: Preloaded with thousands of sample products.
- **Unit and Integration Tests**: Comprehensive test coverage.

## Technical Details
- **Java Version**: 17
- **Spring Boot Version**: 3.x
- **Dependencies**:
  - Spring Data JPA
  - Spring Web
  - Spring Cache
  - Redis
  - H2 Database
  - JUnit 5
  - Mockito

## Functional Details
- **Endpoints**:
  - `GET /products`: Retrieve all products.
  - `GET /products/{id}`: Retrieve a product by ID (cached).
  - `POST /products`: Add a new product.
  - `PUT /products/{id}`: Update an existing product.
  - `DELETE /products/{id}`: Delete a product.
- **Caching**:
  - Product retrieval by ID is cached in Redis.
  - Cache is invalidated on product updates or deletions.

## Setup Instructions
1. Clone the repository.
2. Ensure you have Java 17 and Maven installed.
3. Start a Redis server locally.
4. Run the application using:
   ```bash
   ./mvnw spring-boot:run
   ```
5. Access the application at `http://localhost:8080`.

## Testing
- Run all tests using:
  ```bash
  ./mvnw test
  ```

## Sample Data
- The application preloads the H2 database with 1000+ sample products on startup.

## Future Enhancements
- Add user authentication and authorization.
- Implement pagination for product listing.
- Add support for distributed caching.

## Project Structure Overview

```
RedisCacheJavaSpring/
├── src/
│   ├── main/
│   │   ├── java/com/redis/cache/java/spring/example/
│   │   │   ├── RedisCacheJavaSpringApplication.java  # Main Spring Boot app
│   │   │   ├── config/RedisConfig.java               # Redis config
│   │   │   ├── controller/ProductController.java     # REST API
│   │   │   ├── model/Product.java                    # Product entity
│   │   │   ├── repository/ProductRepository.java     # JPA repository
│   │   │   └── service/ProductService.java           # Business logic & caching
│   └── resources/
│       ├── application.properties                    # App config
│       └── ...
├── test/                                             # Unit & integration tests
├── target/                                           # Build output (ignored)
├── pom.xml                                           # Maven config
└── README.md                                         # Project info
```

## Sample Application Startup Logs

When you run the app, you should see logs like:

```
:: Spring Boot ::                (v3.2.0)
INFO  ... Starting RedisCacheJavaSpringApplication ...
INFO  ... Connecting to Redis at localhost:6379 ...
INFO  ... HikariPool-1 - Starting...
INFO  ... HikariPool-1 - Start completed.
INFO  ... Preloading 1000+ products into H2 database ...
INFO  ... Started RedisCacheJavaSpringApplication in X seconds ...
```

## Sample API Usage

You can interact with the API using curl or Postman. Here are some examples:

- **Get all products:**
  ```bash
  curl -X GET http://localhost:8080/products
  ```
- **Get product by ID (cached):**
  ```bash
  curl -X GET http://localhost:8080/products/1
  ```
- **Add a product:**
  ```bash
  curl -X POST http://localhost:8080/products \
    -H "Content-Type: application/json" \
    -d '{"name":"New Product","description":"Desc","price":99.99}'
  ```
- **Update a product:**
  ```bash
  curl -X PUT http://localhost:8080/products/1 \
    -H "Content-Type: application/json" \
    -d '{"name":"Updated Product","description":"New Desc","price":88.88}'
  ```
- **Delete a product:**
  ```bash
  curl -X DELETE http://localhost:8080/products/1
  ```

Sample response for GET by ID:
```json
{
  "id": 1,
  "name": "Test Product",
  "description": "Sample description",
  "price": 49.99
}
```

## H2 Database Console Access

You can view the in-memory H2 database in your browser:
- Open [http://localhost:8080/h2-console](http://localhost:8080/h2-console)
- JDBC URL: `jdbc:h2:mem:testdb`
- User: `sa` (no password)

## Viewing Redis Cache Contents

To inspect cached products in Redis:
- Open a terminal and run:
  ```bash
  redis-cli
  keys products:*
  get products:1
  ```
- You may see serialized data; use tools like RedisInsight for easier viewing.

## Running Tests & Sample Output

Run all tests:
```bash
./mvnw test
```
Sample output:
```
[INFO] Results:
[INFO] 
[INFO] Tests run: 10, Failures: 0, Errors: 0, Skipped: 0
```
If you see JaCoCo errors about "Unsupported class file major version", run tests with coverage disabled:
```bash
./mvnw -Djacoco.skip=true test
```

## API Documentation & Swagger UI

This project includes interactive API documentation using Swagger UI.

### How to Launch Swagger UI
1. Start your Spring Boot application:
   ```bash
   ./mvnw spring-boot:run
   ```
2. Open your browser and go to:
   [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)
   
   > **Note:** If you visit `/swagger-ui.html` and see a 404 error, use `/swagger-ui/index.html` instead. This is the default for springdoc-openapi 2.x and Spring Boot 3.x.

### What You Can Do
- Explore all available REST API endpoints.
- View request/response models and parameters.
- Try out API requests directly from the browser (GET, POST, PUT, DELETE, etc.).
- See live responses from your running application.

### Notes
- The OpenAPI specification is available at [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs).
- No extra configuration is needed; Swagger UI is enabled by default with the included dependency.

## Troubleshooting

- **Redis not running:**
  - Error: `Could not connect to Redis at localhost:6379`
  - Solution: Start Redis using `redis-server` or Docker as shown above.
- **Port conflicts:**
  - If port 6379 is in use, stop other Redis instances or change `spring.redis.port` in `application.properties`.
- **H2 Console not loading:**
  - Ensure the app is running and check for `/h2-console` endpoint in logs.
- **Cache not working in tests:**
  - Make sure tests use Spring's `@Autowired` for services, not manual instantiation.
- **API returns 404:**
  - Check endpoint URLs and ensure the app is running on the correct port.

---

This project is a starting point for exploring Redis caching with Spring Boot. Feel free to extend it as needed.
