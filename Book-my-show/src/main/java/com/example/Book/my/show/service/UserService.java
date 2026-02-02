package com.example.Book.my.show.service;

import com.example.Book.my.show.repository.UserRepository;
import com.example.Book.my.show.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class UserService {
    @Autowired
    UserRepository userRepository;

    public String addUser(User user) {

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        if (userRepository.existsByMobNo(user.getMobNo())) {
            throw new RuntimeException("Mobile number already registered");
        }

        userRepository.save(user);
        return "User added successfully";
    }

    //update use

    public String updateUser (int id , User user){
        User existingUser  = userRepository.findById(id).get();

        existingUser .setName(user.getName());
        existingUser.setAge(user.getAge());
        existingUser.setEmail(user.getEmail());
        existingUser.setMobNo(user.getMobNo());

        userRepository.save(existingUser);

        return "User updated successfully";

    }

    // get user
    public String getUserById (int id){

      User user =userRepository.findById(id).get();

        return "User: " + user.getName() +
                ", Email: " + user.getEmail() +
                ", Age: " + user.getAge() +
                ", Mobile: " + user.getMobNo();
    }

    //get all user
    public List<User>getAllUsers(){

        return userRepository.findAll();
    }

    //delete user by id
    public String deleteById(int id){
        User user = userRepository.findById(id).get();
        userRepository.delete(user);
        return "delete user  successfully";
    }
}
