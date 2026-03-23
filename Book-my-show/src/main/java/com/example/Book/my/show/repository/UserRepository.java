package com.example.Book.my.show.repository;

import com.example.Book.my.show.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
  //  boolean existsByEmail (String email);
   // boolean existsByMobNo (String mobNo);

   // Email already exists check or moblie number
    List<User> findByEmail(String email);
    List<User> findByMobNo(String mobNo);

    List<User> findByEmailAndIsDeleted (String email , boolean isDeleted);
    List<User> findByIsDeleted (boolean isDeleted);

    User findByUsername(String username);


}
