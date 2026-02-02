package com.example.Book.my.show.controller;


import com.example.Book.my.show.entity.User;
import com.example.Book.my.show.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;
//add user
    @PostMapping("/add_user")
    public String addUser(@RequestBody User user) {

        return userService.addUser(user);
    }

    // update user
    @PutMapping("/update_user/{id}")
    public String updateUser(@PathVariable int id, @RequestBody User user) {

        return userService.updateUser(id, user);
    }

    // get user

    @GetMapping("/get_user/{id}")
    public String getUserById (@PathVariable int id){

        return  userService.getUserById(id);
    }

    //get all user
    @GetMapping("/all")
    public List<User>getAllUsers(){

        return userService.getAllUsers() ;
    }

    //delete user
    @DeleteMapping("/delete_user/{id}")
    public String deleteById (@PathVariable int id){

        return userService.deleteById (id);
    }




}
