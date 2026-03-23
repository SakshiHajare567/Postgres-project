package com.example.Book.my.show.repository;

import com.example.Book.my.show.entity.ShowSeat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShowSeatRepository extends JpaRepository<ShowSeat , Integer> {
}
