package com.example.Book.my.show.repository;

import com.example.Book.my.show.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie , Integer> {


    List<Movie> findByName(String name);

}
