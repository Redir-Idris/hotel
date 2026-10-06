package com.example.hotel.exception;

// Error booking with the requested id does not exist
public class BookingNotFoundException extends RuntimeException {

    public BookingNotFoundException(String message) {
        super(message);
    }
}
