# Bus Travel Booking Management System

Spring Boot 3 (Java 17) + Spring Data JPA + MySQL, with a Bootstrap/JS frontend.

## Run
1. Install MySQL and make sure it is running (optionally run `sql/schema.sql`; otherwise Hibernate creates the table).
2. Edit `src/main/resources/application.properties` -> MySQL username/password.
3. Import into your IDE as an **existing Maven project** (Eclipse/STS: File > Import > Maven > Existing Maven Projects; IntelliJ: open pom.xml).
4. Run `BusBookingApplication`.
5. UI: http://localhost:8080/   |   API base: http://localhost:8080/api/v1/bus-bookings

## Endpoints
| Operation | Method | Path | Status |
|---|---|---|---|
| Add | POST | /api/v1/bus-bookings | 201 |
| List | GET | /api/v1/bus-bookings | 200 |
| Get by id | GET | /api/v1/bus-bookings/{id} | 200 |
| Update | PUT | /api/v1/bus-bookings/{id} | 200 |
| Cancel | DELETE | /api/v1/bus-bookings/{id} | 204 |
| Route report | GET | /api/v1/bus-bookings/reports/route?source=&dest= | 200 |
| Date report | GET | /api/v1/bus-bookings/reports/date?travelDate=yyyy-MM-dd | 200 |
| Passenger report | GET | /api/v1/bus-bookings/reports/passenger?passengerName= | 200 |

Sample body:
```json
{"passengerName":"Ravi Kumar","busNumber":"KA01-1234","source":"Bengaluru","destination":"Mysuru",
 "travelDate":"2026-12-25","seatNumber":12,"ticketFare":350.00}
```
Errors: 400 (source = destination, seat outside 1-50, past date, bad input), 404 (not found), 409 (seat already booked for that bus and date).
