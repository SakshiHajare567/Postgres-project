package com.example.Book.my.show.controller;

import com.example.Book.my.show.dto.requestDto.MovieRequestDto;
import com.example.Book.my.show.dto.responseDto.MovieResponseDto;
import com.example.Book.my.show.exception.MovieNameExistException;
import com.example.Book.my.show.service.impl.MovieServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/movie")

public class MovieController {
    @Autowired
    MovieServiceImpl movieService ;

    @PostMapping("/addMovie")
    public ResponseEntity<MovieResponseDto>addMovie(@RequestBody MovieRequestDto requestDto) throws MovieNameExistException {
        MovieResponseDto response= movieService.addMovie(requestDto);
        return new ResponseEntity<>(response , HttpStatus.OK);
    }

    //update movie

    @PutMapping("/updateMovie/{id}")
    public ResponseEntity<MovieResponseDto>updateMovie(@PathVariable int id , @RequestBody MovieRequestDto requestDto){
        MovieResponseDto response = movieService.updateMovie(id,requestDto);
        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    //delete movie
    @DeleteMapping("/deleteMovie/{id}")
    public ResponseEntity<String> deleteMovie(@PathVariable int id) {
        movieService.deleteMovie(id);
        return new ResponseEntity<>("Movie deleted successfully", HttpStatus.OK);
    }

    //get movie
    @GetMapping("/get_movie/{id}")
    public String getMovieById (@PathVariable int id){

        return  movieService.getMovieById(id);
    }
//    //get all movies
//    @GetMapping("/all_movie")
//    public List<Movie> getAllMovie(){
//
//       return movieService.getAllMovie();
//    }

}
