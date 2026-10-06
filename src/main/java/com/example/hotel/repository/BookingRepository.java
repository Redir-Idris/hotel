package com.example.hotel.repository;

import com.example.hotel.model.Booking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookingRepository {

    // List holding every booking
    private final List<Booking> bookings = new ArrayList<>();

    // Counter giving each new booking a uniq id
    private int nextId = 1;

    // save booking: assign a new id and add to list
    public synchronized Booking save(Booking booking) {
        booking.setId(nextId++);
        bookings.add(booking);
        return booking;
    }

    // Get all the bookings (returns copy, outside cannot change code)
    public synchronized List<Booking> findAll() {
        return new ArrayList<>(bookings);
    }

    // Search by ID with filter (no/have booking)
    public synchronized Optional<Booking> findById(int id) {
        return bookings.stream()
                .filter(booking -> booking.getId() == id)
                .findFirst();
    }

    // Delete booking by id, return true if removed
    public synchronized boolean deleteById(int id) {
        return bookings.removeIf(booking -> booking.getId() == id);
    }

    // Count how many bookings exists for room type
    public synchronized long countByRoomType(String roomType) {
        return bookings.stream()
                .filter(booking -> booking.getRoomType().equals(roomType))
                .count();
    }

}
