
CREATE DATABASE IF NOT EXISTS BusBookingDB;

USE BusBookingDB;

CREATE TABLE IF NOT EXISTS BusBookings (
    BookingID INT AUTO_INCREMENT PRIMARY KEY,
    PassengerName VARCHAR(100) NOT NULL,
    PhoneNumber VARCHAR(10) NOT NULL,
    BusNumber VARCHAR(20) NOT NULL,
    Source VARCHAR(50) NOT NULL,
    Destination VARCHAR(50) NOT NULL,
    TravelDate DATE NOT NULL,
    BusTiming TIME NOT NULL,
    SeatNumber INT NOT NULL,
    TicketFare DECIMAL(10,2) NOT NULL,

    CONSTRAINT chk_seat_number
        CHECK (SeatNumber BETWEEN 1 AND 50),

    CONSTRAINT chk_different_route
        CHECK (Source <> Destination)
);
