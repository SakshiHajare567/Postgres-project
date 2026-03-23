package com.example.Book.my.show.controller;

import com.example.Book.my.show.dto.requestDto.ShowRequestDto;
import com.example.Book.my.show.dto.responseDto.ShowResponseDto;
import com.example.Book.my.show.service.impl.ShowServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/show")
public class ShowController {
    @Autowired
    private ShowServiceImpl showService ;

    @PostMapping("/add_show")
    public ResponseEntity<ShowResponseDto>addShow(@RequestBody ShowRequestDto showRequestDto){
   ShowResponseDto response = showService.addShow(showRequestDto);
     return new ResponseEntity<>(response , HttpStatus.CREATED);
    }

    // Get all shows
    @GetMapping("/all")
    public ResponseEntity<List<ShowResponseDto>> getAllShows() {
        List<ShowResponseDto> shows = showService.getAllShows();
        return new ResponseEntity<>(shows, HttpStatus.OK);
    }

    // Get show by id
    @GetMapping("/{id}")
    public ResponseEntity<ShowResponseDto> getShowById(@PathVariable int id) {
        ShowResponseDto show = showService.getShowById(id);
        return new ResponseEntity<>(show, HttpStatus.OK);
    }

    //update show
    @PutMapping("/update/{id}")
    public ResponseEntity<ShowResponseDto> updateShow(
            @PathVariable int id,
            @RequestBody ShowRequestDto showRequestDto) {

        ShowResponseDto response = showService.updateShow(id, showRequestDto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //delete show
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteShow(@PathVariable int id) {

        showService.deleteShow(id);
        return new ResponseEntity<>("Show deleted successfully", HttpStatus.OK);
    }

}
