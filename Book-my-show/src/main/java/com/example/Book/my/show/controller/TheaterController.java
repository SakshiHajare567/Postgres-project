package com.example.Book.my.show.controller;

import com.example.Book.my.show.dto.requestDto.TheaterRequestDto;
import com.example.Book.my.show.dto.responseDto.TheaterResponseDto;

import com.example.Book.my.show.service.impl.TheaterServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/theater")
public class TheaterController {

    @Autowired
    TheaterServiceImpl theaterService;

    @PostMapping("/add_theater")
    public ResponseEntity<TheaterResponseDto> addTheater(@RequestBody TheaterRequestDto theaterRequestDto) throws Exception{

        TheaterResponseDto response = theaterService.addTheater(theaterRequestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
     //get all theater

    @GetMapping("/all")
    public ResponseEntity<List<TheaterResponseDto>> getAllTheaters() {

        List<TheaterResponseDto> list = theaterService.getAllTheaters();

        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    //get theater by id


    @GetMapping("/{id}")
    public ResponseEntity<TheaterResponseDto> getTheaterById(@PathVariable int id) throws Exception {

        TheaterResponseDto response = theaterService.getTheaterById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //update theater
    @PutMapping("/update/{id}")
    public ResponseEntity<TheaterResponseDto> updateTheater(
            @PathVariable int id,
            @RequestBody TheaterRequestDto theaterRequestDto) throws Exception {

        TheaterResponseDto response = theaterService.updateTheater(id, theaterRequestDto);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteTheater(@PathVariable int id) throws Exception {

        String response = theaterService.deleteTheater(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }




}
