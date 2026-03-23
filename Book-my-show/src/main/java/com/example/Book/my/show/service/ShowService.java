package com.example.Book.my.show.service;

import com.example.Book.my.show.dto.requestDto.ShowRequestDto;
import com.example.Book.my.show.dto.responseDto.ShowResponseDto;

import java.util.List;

public interface ShowService {
    ShowResponseDto addShow(ShowRequestDto dto);

     List<ShowResponseDto> getAllShows();
    ShowResponseDto getShowById(int id);
    ShowResponseDto updateShow(int id, ShowRequestDto showRequestDto);
    void deleteShow(int id);
}
