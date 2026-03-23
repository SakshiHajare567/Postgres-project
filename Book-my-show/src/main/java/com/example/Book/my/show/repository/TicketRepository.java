package com.example.Book.my.show.repository;

import com.example.Book.my.show.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TicketRepository extends JpaRepository<Ticket , Integer> {

}
