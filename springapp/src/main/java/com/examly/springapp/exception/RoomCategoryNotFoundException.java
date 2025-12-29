package com.examly.springapp.exception;

public class RoomCategoryNotFoundException extends RuntimeException {
    public RoomCategoryNotFoundException(String message){
        super(message);
    }
}
