package com.example.Book.my.show.service;

import com.example.Book.my.show.common.CommonResponseDto;
import com.example.Book.my.show.dto.requestDto.UserRequestDto;
import com.example.Book.my.show.dto.responseDto.UserResponseDto;
import com.example.Book.my.show.entity.User;
import com.example.Book.my.show.exception.EmailExistException;
import com.example.Book.my.show.exception.InvalidEmailException;
import com.example.Book.my.show.exception.InvalidMobNumberException;
import com.example.Book.my.show.exception.MobileExistException;

import java.util.List;

public interface UserService {
    CommonResponseDto addUser(UserRequestDto dto) throws EmailExistException, MobileExistException, InvalidEmailException, InvalidMobNumberException;

    String updateUser(int id, User user);
    CommonResponseDto<UserResponseDto> getUserById(int id);
    //String getUserById(int id);

    String deleteById(int id);

    List<User> getAllUsersEmailNotDeleted();


}
