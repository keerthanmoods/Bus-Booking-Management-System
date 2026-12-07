
package com.busbooking.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class BusBookingDTO {

    private Integer bookingId;

    // Passenger name: English letters and spaces only
    @NotBlank(message = "Passenger name is required")
    @Pattern(
        regexp = "^[A-Za-z]+(?: [A-Za-z]+)*$",
        message = "Passenger name must contain English letters and spaces only"
    )
    @Size(max = 100, message = "Passenger name must be at most 100 characters")
    private String passengerName;

    // Customer phone number
    @NotBlank(message = "Phone number is required")
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Enter a valid 10-digit mobile number"
    )
    private String phoneNumber;

    @NotBlank(message = "Bus number is required")
    @Size(max = 20, message = "Bus number must be at most 20 characters")
    private String busNumber;

    @NotBlank(message = "Source is required")
    @Size(max = 50, message = "Source must be at most 50 characters")
    private String source;

    @NotBlank(message = "Destination is required")
    @Size(max = 50, message = "Destination must be at most 50 characters")
    private String destination;

    @NotNull(message = "Travel date is required")
    private LocalDate travelDate;

    // Bus departure time
    @NotNull(message = "Bus departure time is required")
    private LocalTime busTiming;

    @NotNull(message = "Seat number is required")
    @Min(value = 1, message = "Seat number must be between 1 and 50")
    @Max(value = 50, message = "Seat number must be between 1 and 50")
    private Integer seatNumber;

    @NotNull(message = "Ticket fare is required")
    @DecimalMin(
        value = "0.0",
        inclusive = false,
        message = "Ticket fare must be greater than 0"
    )
    @Digits(
        integer = 8,
        fraction = 2,
        message = "Ticket fare must have at most 8 integer and 2 decimal digits"
    )
    private BigDecimal ticketFare;

    public BusBookingDTO() {
    }

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public LocalTime getBusTiming() {
        return busTiming;
    }

    public void setBusTiming(LocalTime busTiming) {
        this.busTiming = busTiming;
    }

    public Integer getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(Integer seatNumber) {
        this.seatNumber = seatNumber;
    }

    public BigDecimal getTicketFare() {
        return ticketFare;
    }

    public void setTicketFare(BigDecimal ticketFare) {
        this.ticketFare = ticketFare;
    }
}
