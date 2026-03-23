package com.example.Book.my.show.service.impl;

import com.example.Book.my.show.dto.requestDto.TicketRequestDto;
import com.example.Book.my.show.dto.responseDto.TicketResponseDto;
import com.example.Book.my.show.entity.Show;
import com.example.Book.my.show.entity.ShowSeat;
import com.example.Book.my.show.entity.Ticket;
import com.example.Book.my.show.entity.User;
import com.example.Book.my.show.repository.ShowRepository;


import com.example.Book.my.show.repository.TicketRepository;
import com.example.Book.my.show.repository.UserRepository;
import com.example.Book.my.show.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TicketServiceImpl implements TicketService {
   @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private UserRepository userRepository;
@Override
    public TicketResponseDto bookTicket(TicketRequestDto requestDto) {
//// 1. Get Show
//        Show show = showRepository.findById(requestDto.getShowId())
//                .orElseThrow(() -> new RuntimeException("Show not found"));
//
//        // 2. Get User
//        User user = userRepository.findById(requestDto.getUserId())
//                .orElseThrow(() -> new RuntimeException("User not found"));
//
//        // 3. Create Ticket Entity
//        Ticket ticket = new Ticket();
//
//        ticket.setShow(show);
//        ticket.setUser(user);
//
//        ticket.setMovieName(show.getMovie().getName());
//        ticket.setShowDate(show.getShowDate());
//        ticket.setShowTime(show.getShowTime());
//        ticket.setTheaterName(show.getTheater().getName());
//
//        // Convert seat list to String
//        String seats = String.join(",", requestDto.getSeats());
//        ticket.setBookedSeats(seats);
//
//        // 4. Calculate total amount
//        double totalAmount = requestDto.getSeats().size() * 200; // example price
//        ticket.setTotalAmount(totalAmount);
//
//        // 5. Save ticket
//        Ticket savedTicket = ticketRepository.save(ticket);
//
//        // 6. Convert to Response DTO
//        TicketResponseDto responseDto = new TicketResponseDto();
//
//        responseDto.setTicketId(savedTicket.getId());
//        responseDto.setMovieName(savedTicket.getMovieName());
//        responseDto.setShowDate(savedTicket.getShowDate());
//        responseDto.setShowTime(savedTicket.getShowTime());
//        responseDto.setTheaterName(savedTicket.getTheaterName());
//        responseDto.setBookedSeats(savedTicket.getBookedSeats());
//        responseDto.setTotalAmount(savedTicket.getTotalAmount());
//
//        return responseDto;
//    }
        // 1. Get Show
        Show show = showRepository.findById(requestDto.getShowId())
                .orElseThrow(() -> new RuntimeException("Show not found"));

        // 2. Get User
        User user = userRepository.findById(requestDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));


        // 3. Convert seats to uppercase (fix case issue)
        List<String> requestedSeats = requestDto.getSeats()
                .stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        // 4. Get all show seats
        List<ShowSeat> showSeats = show.getShowSeatList();

        double totalAmount = 0;

        // 5. Validate seats + calculate price
        for (String seatNo : requestedSeats) {

            ShowSeat matchedSeat = showSeats.stream()
                    .filter(seat -> seat.getSeatNo().equals(seatNo))
                    .findFirst()
                    .orElseThrow(() -> new RuntimeException("Seat not found: " + seatNo));

            if (matchedSeat.isBooked()) {
                throw new RuntimeException("Seat already booked: " + seatNo);
            }

            totalAmount += matchedSeat.getPrice();
            matchedSeat.setBooked(true);
        }

        // 6. Save updated show (important!)
        showRepository.save(show);

        // 7. Create Ticket
        Ticket ticket = new Ticket();

        ticket.setShow(show);
        ticket.setUser(user);

        ticket.setMovieName(show.getMovie().getName());
        ticket.setShowDate(show.getShowDate());
        ticket.setShowTime(show.getShowTime());
        ticket.setTheaterName(show.getTheater().getName());

        ticket.setBookedSeats(String.join(",", requestedSeats));
        ticket.setTotalAmount(totalAmount);
        ticket.setDeleted(false);

        // 8. Save ticket
        Ticket savedTicket = ticketRepository.save(ticket);

        // 9. Convert to Response DTO
        TicketResponseDto responseDto = new TicketResponseDto();

        responseDto.setTicketId(savedTicket.getId());
        responseDto.setMovieName(savedTicket.getMovieName());
        responseDto.setShowDate(savedTicket.getShowDate());
        responseDto.setShowTime(savedTicket.getShowTime());
        responseDto.setTheaterName(savedTicket.getTheaterName());
        responseDto.setBookedSeats(savedTicket.getBookedSeats());
        responseDto.setTotalAmount(savedTicket.getTotalAmount());

        return responseDto;
    }

//    //get
//    @Override
//    public TicketResponseDto getTicketById(int ticketId) {
//
//        Ticket ticket = ticketRepository.findById(ticketId)
//                .orElseThrow(() -> new RuntimeException("Ticket not found"));
//
//        TicketResponseDto responseDto = new TicketResponseDto();
//
//        responseDto.setTicketId(ticket.getId());
//        responseDto.setMovieName(ticket.getMovieName());
//        responseDto.setShowDate(ticket.getShowDate());
//        responseDto.setShowTime(ticket.getShowTime());
//        responseDto.setTheaterName(ticket.getTheaterName());
//        responseDto.setBookedSeats(ticket.getBookedSeats());
//        responseDto.setTotalAmount(ticket.getTotalAmount());
//
//        return responseDto;
//    }


    @Override
    public String deleteTicket(int ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() -> new RuntimeException("Ticket not found"));


        if (ticket.isDeleted()) {
            throw new RuntimeException("Ticket already deleted");
        }

        ticket.setDeleted(true);

        ticketRepository.save(ticket);

        return "Ticket soft deleted successfully";
    }
//get ticket
@Override
public TicketResponseDto getTicketById(int ticketId) {

    Ticket ticket = ticketRepository.findById(ticketId)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ticket not found"));

    if (ticket.isDeleted()) {
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ticket is deleted");
    }

    TicketResponseDto responseDto = new TicketResponseDto();

    responseDto.setTicketId(ticket.getId());
    responseDto.setMovieName(ticket.getMovieName());
    responseDto.setShowDate(ticket.getShowDate());
    responseDto.setShowTime(ticket.getShowTime());
    responseDto.setTheaterName(ticket.getTheaterName());
    responseDto.setBookedSeats(ticket.getBookedSeats());
    responseDto.setTotalAmount(ticket.getTotalAmount());

    return responseDto;
}




    }

