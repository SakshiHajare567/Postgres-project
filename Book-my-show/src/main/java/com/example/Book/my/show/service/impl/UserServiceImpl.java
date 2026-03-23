package com.example.Book.my.show.service.impl;

import com.example.Book.my.show.common.AESUtil;
import com.example.Book.my.show.common.CommonResponseDto;
import com.example.Book.my.show.exception.EmailExistException;
import com.example.Book.my.show.exception.InvalidEmailException;
import com.example.Book.my.show.exception.InvalidMobNumberException;
import com.example.Book.my.show.exception.MobileExistException;
import com.example.Book.my.show.repository.UserRepository;
import com.example.Book.my.show.entity.User;

import com.example.Book.my.show.dto.requestDto.UserRequestDto;
import com.example.Book.my.show.dto.responseDto.UserResponseDto;
import com.example.Book.my.show.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;


@Service

public class UserServiceImpl implements UserService {

    private static final Logger log =
            LoggerFactory.getLogger(UserServiceImpl.class);

    @Autowired
    UserRepository userRepository;

    @Autowired
    private AESUtil aesUtil ;

    @Override
    //add user
    public CommonResponseDto addUser(UserRequestDto dto)
            throws EmailExistException, MobileExistException, InvalidEmailException, InvalidMobNumberException {

        log.info("inside add user start");

        // 1. Email format validation
        if (!isValidEmail(dto.getEmail())) {
            throw new InvalidEmailException("Invalid email format");
        }

        // 2. Mobile format validation
        if (!isValidMobile(dto.getMobNo())) {
            throw new InvalidMobNumberException("Invalid mobile number");
        }

        // 3. Email already exists check
        if (checkEmailAlreadyExistAreNot(dto.getEmail())) {
            throw new EmailExistException("Email already registered");
        }
//
//        // 4. Mobile already exists check
        if (checkMobileAlreadyPresentAreNot(dto.getMobNo())) {
            throw new MobileExistException("Mobile number already registered");
        }

        // DTO → Entity
        User user = new User();
        user.setName(dto.getName());
        user.setAge(dto.getAge());
        user.setMobNo(dto.getMobNo());
        user.setEmail(dto.getEmail());

//        String rawPassword = dto.getPassWord();
//
//        String encryptedPassword = AESUtil.encrypt(rawPassword);
//
//        user.setPassWord(encryptedPassword);

        //  Encrypt password
        String encryptedPassword = aesUtil.encrypt(dto.getPassWord());
        user.setPassWord(encryptedPassword);

        // user.setPassWord(dto.getPassWord());
        user.setDeleted(false);

        User savedUser = userRepository.save(user);

        // Entity → Response DTO
        UserResponseDto response = new UserResponseDto();
        response.setId(savedUser.getId());
        response.setName(savedUser.getName());
        response.setAge(savedUser.getAge());
        response.setMobNo(savedUser.getMobNo());
        response.setEmail(savedUser.getEmail());

//         encryptedPassword = savedUser.getPassWord();
//
//        String decryptedPassword = AESUtil.decrypt(encryptedPassword);
//
//        response.setPassWord(decryptedPassword);
        // decrypt password
        String decryptedPassword = aesUtil.decrypt(savedUser.getPassWord());
        user.setPassWord(decryptedPassword);

        response.setPassWord(savedUser.getPassWord());

        log.info("inside add user end");

        CommonResponseDto responseDto = new CommonResponseDto();
        responseDto.setSuccess(true);
        responseDto.setMessage("User added successfully");
        responseDto.setData(response);

        return responseDto;
    }


//    }

    // method call
    private boolean isValidEmail(String email) {
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return email.matches(emailRegex);
    }

    private boolean isValidMobile(String mobNo) {
        String mobileRegex = "^[6-9]\\d{9}$";
        return mobNo.matches(mobileRegex);
    }

    private boolean checkEmailAlreadyExistAreNot(String email) {
//        List<User> userList = userRepository.findAll();
//
//        for (User user : userList) {
//
//           String userEmail = user.getEmail();
//           log.info("user email "+ userEmail);
//
//            if (userEmail.equals(email)) {
//                return true ;
//            }
//
//        }
//
//        return false ;


        List<User> userList = userRepository.findByEmail(email);
        if (userList.size() > 0) {
            return true;
        }
        return false;
    }


    //check mob no present are not method
    private boolean checkMobileAlreadyPresentAreNot(String mobNo) {
//        List<User>userMobList=userRepository.findAll();
//
//        for(User user : userMobList){
//            String mobNo1 = user.getMobNo();
//
//            log.info("user mobNo "+mobNo1);
//
//            if(mobNo1.equals(mobNo)){
//                return true;
//            }
//        }
//        return false;

        List<User> userList1 = userRepository.findByMobNo(mobNo);
        if (userList1.size() > 0) {
            return true;
        }
        return false;
    }


    //update use

    @Override
    public String updateUser(int id, User user) {
        // 2. Email format validation
        if (!isValidEmail(user.getEmail())) {
            throw new RuntimeException("Invalid email format");
        }

        // 3. Mobile number validation (Indian format)
        if (!isValidMobile(user.getMobNo())) {
            throw new RuntimeException("Invalid mobile number");
        }

        User existingUser = userRepository.findById(id).get();

        existingUser.setName(user.getName());
        existingUser.setAge(user.getAge());
        existingUser.setEmail(user.getEmail());
        existingUser.setMobNo(user.getMobNo());
        existingUser.setUpdatedDate(new Date());

        userRepository.save(existingUser);

        return "User updated successfully";

    }


    // get user
    @Override
//    public String getUserById(int id) {
//
//        User user = userRepository.findById(id).get();
//        // userRepository.findByEmail()
//        return "User: " + user.getName() +
//                ", Email: " + user.getEmail() +
//                ", Age: " + user.getAge() +
//                ", Mobile: " + user.getMobNo();
//    }

    public CommonResponseDto<UserResponseDto> getUserById(int id){

        CommonResponseDto<UserResponseDto> response = new CommonResponseDto<>();

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // convert entity → dto
        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setMobNo(user.getMobNo());
        dto.setAge(user.getAge());
        // decrypt password
        String decryptedPassword = aesUtil.decrypt(user.getPassWord());
        dto.setPassWord(decryptedPassword);
        // dto.setPassWord(user.getPassWord());

        response.setSuccess(true);
        response.setMessage("User fetched successfully");
        response.setData(dto);

        return response;
    }

    //get all user
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }


    //delete user by id
    @Override
    public String deleteById(int id) {
        User user = userRepository.findById(id).get();
        user.setDeleted(true);
        user.setUpdatedDate(new Date());
        userRepository.save(user);
        return "User deleted successfully";
    }

    // get all users whose email is not deleted
    @Override
    public List<User> getAllUsersEmailNotDeleted() {

        return userRepository.findByIsDeleted(false);
    }




}
