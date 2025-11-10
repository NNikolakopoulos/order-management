# Order Management Service

A small Spring Boot microservice for managing e-commerce orders and their order lines. It provides CRUD endpoints under /orders, persists data in PostgreSQL, and includes a scheduler that periodically marks "unprocessed" orders as "processed". A companion Docker Compose file brings up the required databases.

# Quick start

Start infrastructure

docker-compose up -d


PostgreSQL credentials (from the provided compose setup):
username=public_user · password=publicN3xt! · database=public_db

Build & run the app (mvnw)

## from the project root
./mvnw clean package -DskipTests

### option A: run via Spring Boot plugin (dev-friendly)
./mvnw spring-boot:run

### option B: run the packaged jar (after packaging)
java -jar target/*-SNAPSHOT.jar

# API – cURL examples
1) Create order
curl --location 'http://localhost:8080/orders' \
--header 'Content-Type: application/json' \
--header 'Accept: application/json' \
--data '{
    "customerName": null,
    "orderLines": [
      { "productId": "SKU-123", "quantity": 2, "price": 19.99 },
      { "productId": "SKU-456", "quantity": 1, "price": 250.00 }
    ]
  }'

2) Get order by id
curl --location 'http://localhost:8080/orders/2' \
--header 'Accept: application/json'

3) Update order
curl --location --request PUT 'http://localhost:8080/orders/1' \
--header 'Content-Type: application/json' \
--header 'Accept: application/json' \
--data '{
    "customerName": "Acme Corp (Updated)",
    "orderLines": [
      { "productId": "SKU-123", "quantity": 3, "price": 19.99 },
      { "productId": "SKU-789", "quantity": 2, "price": 49.50 }
    ]
  }'

4) Delete order
curl --location --request DELETE 'http://localhost:8080/orders/1'

Notes

The scheduler updates "unprocessed" orders to "processed" automatically at a fixed interval.

Adjust application properties (DB URL, user, pass) to match the Compose services if needed.
