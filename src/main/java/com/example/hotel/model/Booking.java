package com.example.hotel.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class Booking {

    // ID generator
    private int id;

    // Guest name
    @NotBlank(message = "Guest name must not be blank")
    private String guestName;

    // Room Type
    @NotBlank(message = "Room type must not be blank")
    @Pattern(regexp = "Single|Double|Suit",
    message = "Room type must be Single room, Double room or Suit")
    private String roomType;

    // Number of guest allowed per room
    @Min(value = 1, message = "Number of guest must be least 1")
    @Max(value = 3, message = "Number of guest cannot exceed 3")
    private int numberOfGuests;

    // Total price -service
    private double totalPrice;

    public Booking() {
    }

    // Constructor for creating booking
    public Booking(int id, String guestName, String roomType, int numberOfGuests, double totalPrice) {
        this.id = id;
        this.guestName = guestName;
        this.roomType = roomType;
        this.numberOfGuests = numberOfGuests;
        this.totalPrice = totalPrice;
    }

    // id - Getter
    public int getId() {
        return id;
    }

    // id - Setter
    public void setId(int id) {
        this.id = id;
    }

    // guestName - Getter
    public String getGuestName() {
        return guestName;
    }

    // guestName - Setter
    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    // roomType - Getter
    public String getRoomType() {
        return roomType;
    }

    // roomType - Setter
    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    // numberOfGuests - Getter
    public int getNumberOfGuests() {
        return numberOfGuests;
    }

    // numberOfGuest - Setter
    public void setNumberOfGuests(int numberOfGuests) {
        this.numberOfGuests = numberOfGuests;
    }

    // totalPrice - Getter
    public double getTotalPrice() {
        return totalPrice;
    }

    // totalPrice - Setter
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
}