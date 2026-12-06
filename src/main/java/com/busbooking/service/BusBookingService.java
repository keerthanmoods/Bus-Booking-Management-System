package com.busbooking.service;

import com.busbooking.dto.BusBookingDTO;

import java.time.LocalDate;
import java.util.List;

public interface BusBookingService {
    BusBookingDTO addTicket(BusBookingDTO dto);
    List<BusBookingDTO> getAllTickets();
    BusBookingDTO getTicketById(Integer id);
    BusBookingDTO updateTicket(Integer id, BusBookingDTO dto);
    void cancelTicket(Integer id);

    List<BusBookingDTO> reportByRoute(String source, String destination);
    List<BusBookingDTO> reportByDate(LocalDate travelDate);
    List<BusBookingDTO> reportByPassenger(String passengerName);
}
