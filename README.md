# Hotel Booking

A hotel reservation REST API built with Spring Boot and MySQL. Guests can look up available rooms, book a room for a date range and cancel a booking.

## Features

- Search rooms available for a given period
- Book a specific room, with validation that check-in and check-out dates are present and that check-out is after check-in
- Availability check against existing bookings before a reservation is confirmed
- Cancel a booking and fetch a booking by id
- Transactional service layer and DTO-based request and response models

## API

| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/api/rooms/available` | List rooms available for a period |
| `POST` | `/api/bookings` | Book a room |
| `GET` | `/api/bookings/{id}` | Get a booking |
| `POST` | `/api/bookings/{id}/cancel` | Cancel a booking |

## Data model

- **rooms:** id, number (unique), type, description, price per night, active flag
- **bookings:** id, room (foreign key), guest name, guest email, check-in, check-out, status

The schema and sample data are in `src/main/resources/schema.sql` and `data.sql`.

## Tech stack

Java, Spring Boot, Spring Web, Spring Data JPA (Hibernate), MySQL, Lombok, Maven.

## Project structure

```
controller/   REST endpoints (rooms, bookings)
service/      Booking and room business logic
entity/       Room and Booking JPA entities
repository/   Spring Data JPA repositories
dto/          BookingRequest and BookingResponse
```

## Running locally

1. Create a MySQL database and set the connection details in `src/main/resources/application.properties`.
2. Start the service:

```bash
./mvnw spring-boot:run
```
