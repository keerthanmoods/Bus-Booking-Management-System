
package com.busbooking.repository;

import com.busbooking.entity.BusBooking;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface BusRepository extends JpaRepository<BusBooking, Integer> {

    // Find bookings by source and destination
    List<BusBooking> findBySourceIgnoreCaseAndDestinationIgnoreCase(
            String source,
            String destination
    );

    // Find bookings by travel date
    List<BusBooking> findByTravelDate(LocalDate travelDate);

    // Find bookings by passenger name
    List<BusBooking> findByPassengerNameIgnoreCase(String passengerName);

    // Check whether a seat is already booked on a bus for a date
    Optional<BusBooking> findByBusNumberIgnoreCaseAndTravelDateAndSeatNumber(
            String busNumber,
            LocalDate travelDate,
            Integer seatNumber
    );
}
