package com.example.hotel.exception;

// Error message - number of guests is larger than the room type allows
public class GuestCapacityException extends RuntimeException {

    public GuestCapacityException(String message) {
        super(message);
    }
}
