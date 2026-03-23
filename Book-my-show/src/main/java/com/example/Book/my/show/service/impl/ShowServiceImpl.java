package com.example.Book.my.show.service.impl;

import com.example.Book.my.show.common.CommonResponseDto;
import com.example.Book.my.show.dto.requestDto.ShowRequestDto;
import com.example.Book.my.show.dto.responseDto.ShowResponseDto;
import com.example.Book.my.show.dto.responseDto.UserResponseDto;
import com.example.Book.my.show.entity.*;
import com.example.Book.my.show.enums.SeatType;
import com.example.Book.my.show.repository.MovieRepository;
import com.example.Book.my.show.repository.ShowRepository;
import com.example.Book.my.show.repository.TheaterRepository;
import com.example.Book.my.show.service.ShowService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ShowServiceImpl implements ShowService {

    private static final Logger log =
            LoggerFactory.getLogger(ShowServiceImpl.class);

    @Autowired
    ShowRepository showRepository ;

    @Autowired
    MovieRepository movieRepository ;

    @Autowired
    TheaterRepository theaterRepository ;

    @Override
    public ShowResponseDto addShow(ShowRequestDto dto){
        log.info("inside add user start");

        //dto convert to entity
        Show show = new Show();
        show.setShowDate(dto.getShowDate());
        show.setShowTime(dto.getShowTime());
        show.setShowType(dto.getShowType());
        show.setDeleted(false);

        // Set Movie
        Movie movie = movieRepository.findById(dto.getMovieId()).get();
        show.setMovie(movie);

        // Set Theater
        Theater theater = theaterRepository.findById(dto.getTheaterId()).get();
        show.setTheater(theater);

        // Save Show first
        Show savedShow = showRepository.save(show);


        // Create ShowSeats automatically
        List<ShowSeat> showSeatList = new ArrayList<>();

        List<TheaterSeat> theaterSeatList = theater.getTheaterSeatList();

        for(TheaterSeat theaterSeat : theaterSeatList){

            ShowSeat showSeat = new ShowSeat();

            showSeat.setSeatNo(theaterSeat.getSeatNo());
            showSeat.setSeatType(theaterSeat.getSeatType());

            if(theaterSeat.getSeatType() == SeatType.CLASSIC){
                showSeat.setPrice(dto.getClassicSeatPrice());
            }
            else{
                showSeat.setPrice(dto.getPremiumSeatPrice());
            }

            showSeat.setBooked(false);
            showSeat.setShow(savedShow);

            showSeatList.add(showSeat);
        }

        savedShow.setShowSeatList(showSeatList);

        showRepository.save(savedShow);

        // Response
        ShowResponseDto response = new ShowResponseDto();

        response.setId(savedShow.getId());
        response.setShowType(savedShow.getShowType());
        response.setShowDate(savedShow.getShowDate());
        response.setShowTime(savedShow.getShowTime());

        return response;


    }


    // Get All Shows
@Override
    public List<ShowResponseDto> getAllShows() {

        List<Show> showList = showRepository.findAll();

        List<ShowResponseDto> responseList = new ArrayList<>();

        for (Show show : showList) {

            ShowResponseDto dto = new ShowResponseDto();

            dto.setId(show.getId());
            dto.setShowType(show.getShowType());
            dto.setShowTime(show.getShowTime());
            dto.setShowDate(show.getShowDate());

            responseList.add(dto);
        }

        return responseList;
    }

    // Get Show By Id

    @Override

    public ShowResponseDto getShowById(int id) {

        Show show = showRepository.findById(id).get();


        ShowResponseDto dto = new ShowResponseDto();
        dto.setId(show.getId());
        dto.setShowType(show.getShowType());
        dto.setShowTime(show.getShowTime());
        dto.setShowDate(show.getShowDate());

        return dto;
    }

    //update show
    @Override
    public ShowResponseDto updateShow(int id, ShowRequestDto showRequestDto) {

        Show show = showRepository.findById(id).get();

        // update
        show.setShowType(showRequestDto.getShowType());
        show.setShowTime(showRequestDto.getShowTime());
        show.setShowDate(showRequestDto.getShowDate());

        Show updatedShow = showRepository.save(show);

        // entity convert to DTO
        ShowResponseDto dto = new ShowResponseDto();
        dto.setId(updatedShow.getId());
        dto.setShowType(updatedShow.getShowType());
        dto.setShowTime(updatedShow.getShowTime());
        dto.setShowDate(updatedShow.getShowDate());

        return dto;
    }

    //delete
    @Override
    public void deleteShow(int id) {

        Show show = showRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Show not found"));

        if (show.isDeleted()) {
            throw new RuntimeException("Show already deleted");
        }

        show.setDeleted(true);
        showRepository.save(show);
    }

}
