package com.example.Book.my.show.service.impl;

import com.example.Book.my.show.dto.requestDto.MovieRequestDto;
import com.example.Book.my.show.dto.responseDto.MovieResponseDto;
import com.example.Book.my.show.entity.Movie;

import com.example.Book.my.show.exception.MovieNameExistException;
import com.example.Book.my.show.repository.MovieRepository;
import com.example.Book.my.show.service.MovieService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class MovieServiceImpl implements MovieService {
    private static final Logger log =
            LoggerFactory.getLogger(MovieServiceImpl.class);


    @Autowired
    MovieRepository movieRepository ;

    @Override
    public MovieResponseDto addMovie(MovieRequestDto dto)throws MovieNameExistException {
        log.info("inside add movie start");

        if(checkMovieAlreadyExistAreNot(dto.getName())){
            throw new MovieNameExistException("Movie alredy present");
        }

        //Dto convert to entity
        Movie movie = new Movie() ;
        movie.setName(dto.getName());
        movie.setGenre(dto.getGenre());
        movie.setDuration(dto.getDuration());
        movie.setRating(dto.getRating());
        movie.setLanguage(dto.getLanguage());
        movie.setDeleted(false);
       Movie movie1= movieRepository.save(movie);

        // Entity → Response DTO
        MovieResponseDto response = new MovieResponseDto();
        response.setId(movie1.getId());
        response.setName(movie1.getName());
        response.setDuration(movie1.getDuration());
        response.setRating(movie1.getRating());
        response.setLanguage(movie1.getLanguage());
        response.setGenre(movie1.getGenre());
        log.info("inside add movie end");
        return response ;


    }

    //method
    private boolean checkMovieAlreadyExistAreNot(String name){
     List<Movie>movieList =movieRepository.findByName(name);
     if(movieList.size()>0){
         return true;

     }
     return false ;

    }

    //update movie
    @Override
    public MovieResponseDto  updateMovie(int id , MovieRequestDto dto){
        Movie movie = movieRepository.findById(id).get();
        movie.setName(dto.getName());
        movie.setLanguage(dto.getLanguage());
        movie.setRating(dto.getRating());
        movie.setGenre(dto.getGenre());
        movie.setDuration(dto.getDuration());
        movie.setUpdatedDate(new Date());
        Movie updatedMovie = movieRepository.save(movie);

        // Entity convert to Response DTO
        MovieResponseDto response = new MovieResponseDto();
        response.setId(updatedMovie.getId());
        response.setName(updatedMovie.getName());
        response.setLanguage(updatedMovie.getLanguage());
        response.setRating(updatedMovie.getRating());
        response.setGenre(updatedMovie.getGenre());
        response.setDuration(updatedMovie.getDuration());

        return response;


    }

    //delete movie
    @Override
    public String deleteMovie (int id){
       Movie movie = movieRepository.findById(id).get();
        movie.setDeleted(true);
       movie.setUpdatedDate(new Date());
       movieRepository.save(movie);
       return "Movie deleted successfully";


    }

    // get user
    @Override
    public String getMovieById (int id){

       Movie movie = movieRepository.findById(id).get();
        // userRepository.findByEmail()
        return "MovieName: " + movie.getName() +
                ", genre: " + movie.getGenre() +
                ", language: " +movie.getLanguage() +
                ", duration: " + movie.getDuration()+
                ", rating: "+movie.getRating();
    }

//    //get all movie
//    public List<Movie> getAllMovie(){
//
//        return MovieRepository.findAll();
//    }


}
