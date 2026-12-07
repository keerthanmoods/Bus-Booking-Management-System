
package com.busbooking.controller;

import com.busbooking.dto.BusBookingDTO;
import com.busbooking.service.BusBookingService;

import jakarta.validation.Valid;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/v1/bus-bookings")
public class BusBookingController {

    private final BusBookingService service;

    public BusBookingController(BusBookingService service) {
        this.service = service;
    }

    // Add new booking
    @PostMapping
    public ResponseEntity<BusBookingDTO> addTicket(
            @Valid @RequestBody BusBookingDTO dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.addTicket(dto));
    }

    // Get all bookings
    @GetMapping
    public ResponseEntity<List<BusBookingDTO>> getAll() {

        return ResponseEntity.ok(service.getAllTickets());
    }

    // Get booking by ID
    @GetMapping("/{id}")
    public ResponseEntity<BusBookingDTO> getById(
            @PathVariable Integer id) {

        return ResponseEntity.ok(service.getTicketById(id));
    }

    // Update booking
    @PutMapping("/{id}")
    public ResponseEntity<BusBookingDTO> update(
            @PathVariable Integer id,
            @Valid @RequestBody BusBookingDTO dto) {

        return ResponseEntity.ok(
                service.updateTicket(id, dto)
        );
    }

    // Cancel booking
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(
            @PathVariable Integer id) {

        service.cancelTicket(id);

        return ResponseEntity.noContent().build();
    }

    // Report bookings by route
    @GetMapping("/reports/route")
    public ResponseEntity<List<BusBookingDTO>> reportByRoute(
            @RequestParam String source,
            @RequestParam String dest) {

        return ResponseEntity.ok(
                service.reportByRoute(source, dest)
        );
    }

    // Report bookings by travel date
    @GetMapping("/reports/date")
    public ResponseEntity<List<BusBookingDTO>> reportByDate(
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate travelDate) {

        return ResponseEntity.ok(
                service.reportByDate(travelDate)
        );
    }

    // Report bookings by passenger name
    @GetMapping("/reports/passenger")
    public ResponseEntity<List<BusBookingDTO>> reportByPassenger(
            @RequestParam String passengerName) {

        return ResponseEntity.ok(
                service.reportByPassenger(passengerName)
        );
    }
}
