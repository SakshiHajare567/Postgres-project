package com.example.Book.my.show.service.impl;

import com.example.Book.my.show.dto.requestDto.TheaterRequestDto;
import com.example.Book.my.show.dto.responseDto.TheaterResponseDto;
import com.example.Book.my.show.entity.Theater;
import com.example.Book.my.show.entity.TheaterSeat;
import com.example.Book.my.show.enums.SeatType;
import com.example.Book.my.show.repository.TheaterRepository;
import com.example.Book.my.show.service.TheaterService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



import java.util.ArrayList;
import java.util.List;

@Service
public class TheaterServiceImpl implements TheaterService {

    private static final Logger log =
            LoggerFactory.getLogger(TheaterServiceImpl.class);

    @Autowired
    TheaterRepository theaterRepository ;

@Override
    public TheaterResponseDto addTheater(TheaterRequestDto dto) throws Exception {
        log.info("inside add user start");

        if(dto.getName()==null || dto.getLocation()==null){
            throw new Exception("Name and location of theater are required");
        }

// 1️Dto to entity
        Theater theater = new Theater();
        theater.setName(dto.getName());
        theater.setLocation(dto.getLocation());
        theater.setDeleted(false);

        // set a theater seat

        List<TheaterSeat> seatList = new ArrayList<>();

        int classicSeats = dto.getClassicSetsCount();
        int premiumSeats = dto.getPremiumSetsCount();

        // Create Classic Seats
        for(int i = 1; i <= classicSeats; i++){

            TheaterSeat seat = new TheaterSeat();
            seat.setSeatNo("C" + i);
            seat.setSeatType(SeatType.CLASSIC);

            seat.setTheater(theater);

            seatList.add(seat);
        }

        // Create Premium Seats
        for(int i = 1; i <= premiumSeats; i++){

            TheaterSeat seat = new TheaterSeat();
            seat.setSeatNo("P" + i);
            seat.setSeatType(SeatType.PREMIUM);

            seat.setTheater(theater);

            seatList.add(seat);
        }

        // ️Set Seat List to Theater
        theater.setTheaterSeatList(seatList);

        // Save Theater
        Theater savedTheater = theaterRepository.save(theater);

        //Entity  Convert to Response DTO
        TheaterResponseDto response = new TheaterResponseDto();

        response.setId(savedTheater.getId());
        response.setName(savedTheater.getName());
        response.setLocation(savedTheater.getLocation());
        response.setCreatedDate(savedTheater.getCreatedDate());
        response.setUpdatedDate(savedTheater.getUpdatedDate());

        log.info("inside add theater end");

        return response;

    }


    //  Get All Theaters
@Override
    public List<TheaterResponseDto> getAllTheaters() {

        List<Theater> theaters = theaterRepository.findAll();

        List<TheaterResponseDto> responseList = new ArrayList<>();

        for (Theater theater : theaters) {

            TheaterResponseDto dto = new TheaterResponseDto();

            dto.setName(theater.getName());
            dto.setLocation(theater.getLocation());

            responseList.add(dto);
        }

        return responseList;
    }

    //  Get Theater By ID
@Override
    public TheaterResponseDto getTheaterById(int id) throws Exception {

        Theater theater = theaterRepository.findById(id).get();
                //.orElseThrow(() -> new Exception("Theater not found"));

        TheaterResponseDto dto = new TheaterResponseDto();

        dto.setName(theater.getName());
        dto.setLocation(theater.getLocation());

        return dto;
    }

    //update theater
    @Override
    public TheaterResponseDto updateTheater(int id, TheaterRequestDto dto) throws Exception {

        Theater theater = theaterRepository.findById(id)
                .orElseThrow(() -> new Exception("Theater not found"));

        // update values
        theater.setName(dto.getName());
        theater.setLocation(dto.getLocation());

        // save updated data
        theater = theaterRepository.save(theater);

        // response
        TheaterResponseDto response = new TheaterResponseDto();
        response.setName(theater.getName());
        response.setLocation(theater.getLocation());

        return response;
    }

    //delete
@Override
    public String deleteTheater(int id) throws Exception {

        Theater theater = theaterRepository.findById(id).get();


        if (theater.isDeleted()) {
            throw new Exception("Theater already deleted");
        }

        theater.setDeleted(true);

        theaterRepository.save(theater);

        return "Theater deleted successfully";
    }



}
