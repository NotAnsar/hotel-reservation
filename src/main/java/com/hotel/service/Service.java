package com.hotel.service;

import com.hotel.entities.Booking;
import com.hotel.entities.Room;
import com.hotel.entities.User;
import com.hotel.enums.RoomType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Service {
    private List<Room> rooms;
    private List<User> users;
    private List<Booking> bookings;

    public Service() {
        this.rooms = new ArrayList<>();
        this.users = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }

    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
        if (roomNumber < 0) {
            throw new IllegalArgumentException("Invalid room number");

        }
        if (roomPricePerNight < 0) {
            throw new IllegalArgumentException("Invalid room price per night");
        }

        // Check if the room already exists
        Room existingRoom = findRoomByNumber(roomNumber);

        if (existingRoom != null) {
            // If it exists update the room type and price
            existingRoom.setRoomType(roomType);
            existingRoom.setPricePerNight(roomPricePerNight);
        } else {
            rooms.add(new Room(roomNumber, roomType, roomPricePerNight));
        }
    }

    public void bookRoom(int userId, int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        try {
            if (checkIn.isAfter(checkOut)) {
                throw new IllegalArgumentException("Check-in date cannot be after check-out date");
            }
            User user = findUserById(userId);
            Room room = findRoomByNumber(roomNumber);

            if (user == null) {
                throw new IllegalArgumentException("User not found");
            }
            if (room == null) {
                throw new IllegalArgumentException("Room not found");
            }

            Booking tempBooking = new Booking(user, room, checkIn, checkOut);
            if (user.getBalance() < tempBooking.getTotalCost()) {
                throw new IllegalArgumentException("Insufficient balance");
            }

            if (!isRoomAvailable(roomNumber, checkIn, checkOut)) {
                throw new IllegalArgumentException("Room not available");
            }

            bookings.add(tempBooking);
            user.setBalance(user.getBalance() - tempBooking.getTotalCost());

            System.out.println("Booking successful: " + tempBooking);
        } catch (Exception e) {
            System.out.println("Booking failed: " + e.getMessage());
        }
    }

    public void printAll() {
        System.out.println("Rooms:");
        for (int i = rooms.size() - 1; i >= 0; i--) {
            System.out.println(rooms.get(i));
        }

        System.out.println("\nUsers:");
        for (int i = users.size() - 1; i >= 0; i--) {
            System.out.println(users.get(i));
        }

        System.out.println("\nBookings:");
        for (int i =bookings.size() - 1; i >= 0; i--) {
            System.out.println(bookings.get(i));
        }
    }

    public void setUser(int userId, int balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        if (userId < 0) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        User existingUser = findUserById(userId);

        if (existingUser != null) {
            existingUser.setBalance(balance);
        } else {
            User newUser = new User(userId, balance);
            users.add(newUser);
        }
    }

    public void printAllUsers() {
        for (int i = users.size() - 1; i >= 0; i--) {
            System.out.println(users.get(i));
        }
    }

    // helper methods
    private Room findRoomByNumber(int roomNumber) {
        for (Room room : rooms) {
            if (room.getNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    private User findUserById(int userId) {
        for (User user : users) {
            if (user.getId() == userId) {
                return user;
            }
        }
        return null;
    }

    private boolean isRoomAvailable(int roomNumber, LocalDate checkIn, LocalDate checkOut) {
        for (Booking booking : bookings) {
            if (booking.getRoom().getNumber() == roomNumber) {
                // Check for date overlap: NOT (new checkout <= existing checkin OR new checkin >= existing checkout)
                if (!(checkOut.isBefore(booking.getcheckIn()) || checkOut.isEqual(booking.getcheckIn()) ||
                      checkIn.isAfter(booking.getcheckOut()) || checkIn.isEqual(booking.getcheckOut()))) {
                    return false;
                }
            }
        }
        return true;
    }

    // Getter methods for testing and read-only access
    public List<Room> getRooms() {
        return Collections.unmodifiableList(rooms);
    }

    public List<User> getUsers() {
        return Collections.unmodifiableList(users);
    }

    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }
}
