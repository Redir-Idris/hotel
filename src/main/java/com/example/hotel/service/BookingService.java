package com.example.hotel.service;

import com.example.hotel.exception.BookingNotFoundException;
import com.example.hotel.exception.GuestCapacityException;
import com.example.hotel.exception.RoomFullyBookedException;
import com.example.hotel.model.Booking;
import com.example.hotel.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

// Logic: price, guest capacity, room inventory
@Service
public class BookingService {

    // Price per night for each room type
    private static final Map<String, Double> PRICES = Map.of(
            "Single room", 500.0,
            "Double room", 1000.0,
            "Suit", 2000.0
    );

    private static final Map<String, Integer> GUEST_CAPACITY = Map.of(
            "Single room", 1,
            "Double room", 2,
            "Suit", 3
    );

    private static final Map<String, Integer> ROOM_STOCK = Map.of(
            "Single room", 10,
            "Double room", 7,
            "Suit", 3
    );

    // Repository injected by Spring
    private final BookingRepository bookingRepository;

    // Constructor injection
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // Show every roomType and available rooms
    public Map<String, Integer> getAvailableRooms() {
        Map<String, Integer> available = new LinkedHashMap<>();
        for (String roomType : List.of("Single room", "Double room", "Suit")) {
            long booked = bookingRepository.countByRoomType(roomType);
            available.put(roomType, ROOM_STOCK.get(roomType) - (int) booked);
        }
        return available;
    }

    // Get all bookings / ADMIN
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Create a booking: check capacity and stock, calculate price, save
    public synchronized Booking createBooking(Booking booking) {
        String roomType = booking.getRoomType();

        // 1. Too many guests for this room type?
        int maxGuests = GUEST_CAPACITY.get(roomType);
        if (booking.getNumberOfGuests() > maxGuests) {
            throw new GuestCapacityException(
                    roomType + " allow at most " + maxGuests + " guest(s), but "
                    + booking.getNumberOfGuests() + " were requested ");
        }

        // 2. is this specific room type sold out?
        long booked = bookingRepository.countByRoomType(roomType);
        if (booked >= ROOM_STOCK.get(roomType)) {
            throw new RoomFullyBookedException("No " + roomType + " available");
        }

        // Calculate the price on the server
        booking.setTotalPrice(PRICES.get(roomType));

        // Save and return the booking with its new id
        return bookingRepository.save(booking);
    }

    // Delete booking by id, throw error if not exist
    public void deleteBooking(int id) {
        boolean deleted = bookingRepository.deleteById(id);
        if (!deleted) {
            throw new BookingNotFoundException("Booking with id " + id + " not found");
        }
    }
}
