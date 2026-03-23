package com.example.Book.my.show.repository;

import com.example.Book.my.show.entity.Theater;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TheaterRepository extends JpaRepository<Theater , Integer> {
}
