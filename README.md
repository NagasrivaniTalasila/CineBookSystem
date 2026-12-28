# CineBook – Movie Ticket Booking
A small full-stack learning project using Java 17, Spring Boot 3, Angular 16 (NgModule), and in-memory storage.

## Requirements
- Java 17
- Maven 3.8+
- Node.js 18+
- Angular CLI 16

## Backend
Open `cinebook-backend` in Eclipse as an existing Maven project.

Backend URL: `http://localhost:8080`

## Frontend
Open `cinebook-frontend` in VS Code.

Frontend URL: `http://localhost:4200`

The Angular development proxy forwards `/api` requests to `http://localhost:8080`.

## Try concurrent bookings
The theatre starts with 10 seats. Open the dashboard and submit bookings, or use the API repeatedly. For example, submit three requests close together for 4, 3, and 5 tickets. The synchronized booking operation ensures the total successful bookings never exceed 10.

## API
- `GET /api/theatre` – current seat count and booking history
- `POST /api/bookings` – book tickets

Example request:
json
{
  "customerName": "Customer 1",
  "tickets": 4
}

## Learning points
1. `ExecutorService` runs booking tasks on a fixed thread pool.
2. Multiple HTTP requests can be handled concurrently.
3. `synchronized` makes checking and reducing available seats one atomic operation.
4. Without synchronization, two threads could both read the same available-seat count and oversell tickets.
5. The data is in memory, so it resets when the backend restarts.
