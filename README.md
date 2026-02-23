# Bike Store API

A Spring Boot RESTful API for managing a bicycle store. This project provides endpoints to manage bikes, manufacturers, categories, and accessories.

## Technologies Used
- **Java 17+** (Assuming based on Spring Boot 3 / modern standards)
- **Spring Boot** (Web, Data JPA)
- **HSQLDB** (In-memory / local disk database)
- **Gradle** (Build tool)

## Features
- **Bikes**: CRUD operations, search by model and price, retrieve full details.
- **Manufacturers**: CRUD operations, retrieve statistics and reports.
- **Categories**: Manage bike categories.
- **Accessories**: Manage bike accessories and attach them to specific bikes.
- **Bike Details**: Manage specific frame and brake details.

## Project Structure
- `src/main/java`: Contains the application source code (Controllers, Services, Repositories, Entities).
- `src/main/resources`: Contains configuration files like `application.properties`.
- `db/`: Contains HSQLDB runnable scripts and the database JAR for local development.
- `Projekt_API.postman_collection.json`: A Postman collection containing all API requests for easy testing.

## Getting Started

### Prerequisites
- JDK 17 or higher
- [Postman](https://www.postman.com/) (optional, for testing endpoints)

### Running the Database
The project uses a local HSQLDB database. To start it:
1. Navigate to the `db/` directory.
2. Run the database server script:
   ```bash
   cd db
   sh runHSQLDBServer.sh
   ```

### Running the Application
You can run the application using the Gradle wrapper included in the project:
```bash
./gradlew bootRun
```
The application will start on `http://localhost:8080`.

### Testing the API
You can import the provided `Projekt_API.postman_collection.json` into Postman to test the available endpoints.

## API Endpoints Summary
- `GET /api/db/bikes` - Get all bikes
- `POST /api/db/bikes` - Create a new bike
- `GET /api/db/bikes/search?model={model}&minPrice={price}` - Search bikes
- `GET /api/db/manufacturers` - Get all manufacturers
- `GET /api/db/categories` - Get all categories
- `GET /api/db/accessories` - Get all accessories

(See the Postman collection for the full list of endpoints and required request bodies).
