package com.example.Book.my.show.service;

import com.example.Book.my.show.dto.requestDto.MovieRequestDto;
import com.example.Book.my.show.dto.responseDto.MovieResponseDto;
import com.example.Book.my.show.exception.MovieNameExistException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

public interface MovieService {
     MovieResponseDto addMovie(MovieRequestDto dto)throws MovieNameExistException;

    MovieResponseDto  updateMovie(int id , MovieRequestDto dto);

    public String deleteMovie (int id);

    public String getMovieById (int id);

}
