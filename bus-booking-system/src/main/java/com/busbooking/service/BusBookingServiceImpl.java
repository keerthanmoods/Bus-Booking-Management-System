package com.busbooking.service;

import com.busbooking.dto.BusBookingDTO;
import com.busbooking.entity.BusBooking;
import com.busbooking.exception.BadRequestException;
import com.busbooking.exception.DuplicateSeatException;
import com.busbooking.exception.ResourceNotFoundException;
import com.busbooking.repository.BusRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class BusBookingServiceImpl implements BusBookingService {

    private static final int MIN_SEAT = 1;
    private static final int MAX_SEAT = 50;

    private final BusRepository repository;

    public BusBookingServiceImpl(BusRepository repository) {
        this.repository = repository;
    }

    @Override
    public BusBookingDTO addTicket(BusBookingDTO dto) {
        validate(dto, null);
        BusBooking entity = toEntity(dto);
        entity.setBookingId(null);
        return toDto(repository.save(entity));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusBookingDTO> getAllTickets() {
        return repository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BusBookingDTO getTicketById(Integer id) {
        return toDto(findOrThrow(id));
    }

    @Override
    public BusBookingDTO updateTicket(Integer id, BusBookingDTO dto) {
        BusBooking existing = findOrThrow(id);
        validate(dto, id);
        existing.setPassengerName(dto.getPassengerName().trim());
        existing.setBusNumber(dto.getBusNumber().trim());
        existing.setSource(dto.getSource().trim());
        existing.setDestination(dto.getDestination().trim());
        existing.setTravelDate(dto.getTravelDate());
        existing.setSeatNumber(dto.getSeatNumber());
        existing.setTicketFare(dto.getTicketFare());
        return toDto(repository.save(existing));
    }

    @Override
    public void cancelTicket(Integer id) {
        repository.delete(findOrThrow(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusBookingDTO> reportByRoute(String source, String destination) {
        return repository.findBySourceIgnoreCaseAndDestinationIgnoreCase(source.trim(), destination.trim())
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusBookingDTO> reportByDate(LocalDate travelDate) {
        return repository.findByTravelDate(travelDate).stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BusBookingDTO> reportByPassenger(String passengerName) {
        return repository.findByPassengerNameIgnoreCase(passengerName.trim())
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    // ---------------- helpers ----------------

    private void validate(BusBookingDTO dto, Integer currentId) {
        if (dto.getSource().trim().equalsIgnoreCase(dto.getDestination().trim())) {
            throw new BadRequestException("Source and destination must be different");
        }
        if (dto.getSeatNumber() < MIN_SEAT || dto.getSeatNumber() > MAX_SEAT) {
            throw new BadRequestException("Seat number must be between " + MIN_SEAT + " and " + MAX_SEAT);
        }
        if (dto.getTravelDate().isBefore(LocalDate.now())) {
            throw new BadRequestException("Travel date must be today or a future date");
        }
        repository.findByBusNumberIgnoreCaseAndTravelDateAndSeatNumber(
                        dto.getBusNumber().trim(), dto.getTravelDate(), dto.getSeatNumber())
                .ifPresent(b -> {
                    if (currentId == null || !b.getBookingId().equals(currentId)) {
                        throw new DuplicateSeatException("Seat " + dto.getSeatNumber() + " on bus "
                                + dto.getBusNumber() + " is already booked for " + dto.getTravelDate());
                    }
                });
    }

    private BusBooking findOrThrow(Integer id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + id));
    }

    private BusBooking toEntity(BusBookingDTO d) {
        BusBooking e = new BusBooking();
        e.setBookingId(d.getBookingId());
        e.setPassengerName(d.getPassengerName().trim());
        e.setBusNumber(d.getBusNumber().trim());
        e.setSource(d.getSource().trim());
        e.setDestination(d.getDestination().trim());
        e.setTravelDate(d.getTravelDate());
        e.setSeatNumber(d.getSeatNumber());
        e.setTicketFare(d.getTicketFare());
        return e;
    }

    private BusBookingDTO toDto(BusBooking e) {
        BusBookingDTO d = new BusBookingDTO();
        d.setBookingId(e.getBookingId());
        d.setPassengerName(e.getPassengerName());
        d.setBusNumber(e.getBusNumber());
        d.setSource(e.getSource());
        d.setDestination(e.getDestination());
        d.setTravelDate(e.getTravelDate());
        d.setSeatNumber(e.getSeatNumber());
        d.setTicketFare(e.getTicketFare());
        return d;
    }
}
