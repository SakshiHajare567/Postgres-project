package com.example.Book.my.show.service;

import com.example.Book.my.show.dto.requestDto.TicketRequestDto;
import com.example.Book.my.show.dto.responseDto.TicketResponseDto;

public interface TicketService {
    TicketResponseDto bookTicket(TicketRequestDto requestDto);
    TicketResponseDto getTicketById(int ticketId);
    String deleteTicket(int ticketId);
}
