package com.example.Book.my.show.exception;

//check email already present are not
public class EmailExistException extends Exception{
      public EmailExistException(String message){

          super(message);
    }

}
