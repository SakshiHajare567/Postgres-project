package com.example.Book.my.show.controller;

import com.example.Book.my.show.dto.requestDto.TicketRequestDto;
import com.example.Book.my.show.dto.responseDto.TicketResponseDto;
import com.example.Book.my.show.service.impl.TicketServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ticket")
public class TicketController {
    @Autowired
    TicketServiceImpl ticketService ;

    @PostMapping("/book")
    public ResponseEntity<TicketResponseDto> bookTicket (@RequestBody TicketRequestDto requestDto)  {
        TicketResponseDto  response= ticketService.bookTicket(requestDto);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    // Get by ID
    @GetMapping("/{id}")
    public TicketResponseDto getTicket(@PathVariable int id) {
        return ticketService.getTicketById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteTicket(@PathVariable int id) {
        return ticketService.deleteTicket(id);
    }




}
