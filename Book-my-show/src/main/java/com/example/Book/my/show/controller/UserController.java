package com.example.Book.my.show.controller;


import com.example.Book.my.show.common.CommonResponseDto;
import com.example.Book.my.show.entity.User;
import com.example.Book.my.show.dto.requestDto.UserRequestDto;
import com.example.Book.my.show.dto.responseDto.UserResponseDto;
import com.example.Book.my.show.exception.EmailExistException;
import com.example.Book.my.show.exception.InvalidEmailException;
import com.example.Book.my.show.exception.InvalidMobNumberException;
import com.example.Book.my.show.exception.MobileExistException;
import com.example.Book.my.show.service.UserService;
import com.example.Book.my.show.service.impl.UserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userService;
//add user
//    @PostMapping("/add_user")
//    public ResponseEntity<String> addUser(@RequestBody User user) {
//
//        String respose = userService.addUser(user);
//        return ResponseEntity.status(HttpStatus.OK).body(respose);
//    }


    @PostMapping("/add_user")
    public ResponseEntity<CommonResponseDto> addUser(@RequestBody UserRequestDto requestDto)
            throws EmailExistException , MobileExistException , InvalidEmailException , InvalidMobNumberException {

        CommonResponseDto response = userService.addUser(requestDto);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }


    // update user
    @PutMapping("/update_user/{id}")
    public String updateUser(@PathVariable int id, @RequestBody User user) {
        try{
            return userService.updateUser(id, user);
        }
        catch (Exception e){
            return e.getMessage();
        }


    }

    // get user
    @GetMapping("/get_user/{id}")
    public ResponseEntity<CommonResponseDto> getUserById(@PathVariable int id){

        CommonResponseDto<UserResponseDto> response = userService.getUserById(id);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
//
//    @GetMapping("/get_user/{id}")
//    public String getUserById (@PathVariable int id){
//
//        return  userService.getUserById(id);
//    }

//    //get all user
//    @GetMapping("/all")
//    public List<User>getAllUsers(){
//
//        return userService.getAllUsers() ;
//    }

    //delete user
    @DeleteMapping("/delete_user/{id}")
    public String deleteById (@PathVariable int id) {

        return userService.deleteById(id);


    }

    @GetMapping("/all_active_users")
    public List<User> getAllUsersEmailNotDeleted(){
        return userService.getAllUsersEmailNotDeleted();
    }
}
