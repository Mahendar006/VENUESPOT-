# VenueSpot

VenueSpot is a Spring Boot application for managing event venues. It provides REST APIs for venues, bookings, and reviews, along with Swagger UI for testing endpoints.

## Features

- Create, read, update, and delete venues
- Manage venue bookings
- Add and view venue reviews
- Swagger API documentation
- PostgreSQL database integration

## Tech Stack

- Java 21
- Spring Boot 3.2.3
- Spring Data JPA
- Spring Security
- PostgreSQL
- Maven

## Prerequisites

Before running this project, make sure you have:

- Java 21 installed
- Maven installed or use the provided Maven wrapper
- PostgreSQL running locally

## Database Setup

Create a PostgreSQL database named `venuespot_db`.

Update the database credentials in [src/main/resources/application.properties](src/main/resources/application.properties) if needed:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/venuespot_db
spring.datasource.username=postgres
spring.datasource.password=root
```

## Run the Application

On Windows PowerShell:

```powershell
cd c:\Users\mutya\Downloads\venuespot\venuespot
.\mvnw.cmd spring-boot:run
```

On Linux/Mac:

```bash
./mvnw spring-boot:run
```

## Access URLs

Once the app is running, you can open:

- Frontend: http://localhost:8082/
- Venue API: http://localhost:8082/api/venues
- Swagger UI: http://localhost:8082/swagger-ui/index.html

## Sample POST Request for Venue

Use the following JSON body in Swagger UI or Postman:

```json
{
  "name": "Test Venue",
  "location": "Test City",
  "price": 1000,
  "capacity": 50,
  "description": "Test"
}
```

## Project Structure

```text
src/main/java/com/venuespot
  - controller
  - model
  - repository
  - service
  - config
  - exception
src/main/resources
  - application.properties
  - static/
```

## Push to GitHub

If you want to upload this project to GitHub, run:

```bash
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin <your-github-repo-url>
git push -u origin main
```

## Notes

- If port `8082` is already in use, change the port in [src/main/resources/application.properties](src/main/resources/application.properties) or stop the process using that port.
- The app currently uses permissive security settings for development and Swagger access.
