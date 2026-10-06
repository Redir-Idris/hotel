package com.example.hotel.exception;

// Error message: room type has no available rooms left
public class RoomFullyBookedException extends RuntimeException {

    // message sent to parent class
    public RoomFullyBookedException(String message) {
        super(message);
    }
}
