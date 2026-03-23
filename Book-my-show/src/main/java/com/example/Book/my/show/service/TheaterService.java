package com.example.Book.my.show.service;

import com.example.Book.my.show.dto.requestDto.TheaterRequestDto;
import com.example.Book.my.show.dto.responseDto.TheaterResponseDto;

import java.util.List;

public interface TheaterService {
     TheaterResponseDto addTheater(TheaterRequestDto dto) throws Exception;
    List<TheaterResponseDto> getAllTheaters();
    TheaterResponseDto getTheaterById(int id) throws Exception;
    TheaterResponseDto updateTheater(int id, TheaterRequestDto dto) throws Exception;
    String deleteTheater(int id) throws Exception;
}
