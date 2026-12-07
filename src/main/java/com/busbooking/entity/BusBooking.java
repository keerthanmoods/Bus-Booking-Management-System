
package com.busbooking.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "BusBookings")
public class BusBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BookingID")
    private Integer bookingId;

    @Column(name = "PassengerName", nullable = false, length = 100)
    private String passengerName;

    @Column(name = "PhoneNumber", nullable = false, length = 10)
    private String phoneNumber;

    @Column(name = "BusNumber", nullable = false, length = 20)
    private String busNumber;

    @Column(name = "Source", nullable = false, length = 50)
    private String source;

    @Column(name = "Destination", nullable = false, length = 50)
    private String destination;

    @Column(name = "TravelDate", nullable = false)
    private LocalDate travelDate;

    @Column(name = "BusTiming", nullable = false)
    private LocalTime busTiming;

    @Column(name = "SeatNumber", nullable = false)
    private Integer seatNumber;

    @Column(name = "TicketFare", nullable = false, precision = 10, scale = 2)
    private BigDecimal ticketFare;

    public BusBooking() {
    }

    // Booking ID
    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    // Passenger Name
    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    // Phone Number
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Bus Number
    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    // Source
    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    // Destination
    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    // Travel Date
    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    // Bus Departure Time
    public LocalTime getBusTiming() {
        return busTiming;
    }

    public void setBusTiming(LocalTime busTiming) {
        this.busTiming = busTiming;
    }

    // Seat Number
    public Integer getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(Integer seatNumber) {
        this.seatNumber = seatNumber;
    }

    // Ticket Fare
    public BigDecimal getTicketFare() {
        return ticketFare;
    }

    public void setTicketFare(BigDecimal ticketFare) {
        this.ticketFare = ticketFare;
    }
}
