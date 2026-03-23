package com.example.Book.my.show.repository;

import com.example.Book.my.show.entity.TheaterSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TheaterSeatRepository extends JpaRepository<TheaterSeat ,Integer> {
}
