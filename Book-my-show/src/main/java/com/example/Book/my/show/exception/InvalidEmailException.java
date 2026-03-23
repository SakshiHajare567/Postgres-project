package com.example.Book.my.show.exception;

//check email valid are not (Verify whether the email address is correct or not.)
public class InvalidEmailException extends Exception{
    public InvalidEmailException(String message){
        super(message);
    }

}
