package com.example.Book.my.show.repository;

import com.example.Book.my.show.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    boolean existsByEmail (String email);
    boolean existsByMobNo (String mobNo);
}
