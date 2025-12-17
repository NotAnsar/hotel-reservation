package com.hotel.service;

import com.hotel.enums.RoomType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {
    private Service service;

    @BeforeEach
    void setUp() {
        service = new Service();
    }

    // ==================== Room Tests ====================

    @Test
    @DisplayName("Should create a room successfully")
    void shouldCreateRoom() {
        service.setRoom(1, RoomType.STANDARD, 100);
        assertEquals(1, service.getRooms().size());
        assertEquals(RoomType.STANDARD, service.getRooms().get(0).getRoomType());
    }

    @Test
    @DisplayName("Should update existing room")
    void shouldUpdateExistingRoom() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setRoom(1, RoomType.SUITE, 500);
        
        assertEquals(1, service.getRooms().size());
        assertEquals(RoomType.SUITE, service.getRooms().get(0).getRoomType());
        assertEquals(500, service.getRooms().get(0).getPricePerNight());
    }

    @Test
    @DisplayName("Should throw exception for negative room number")
    void shouldThrowForNegativeRoomNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> service.setRoom(-1, RoomType.STANDARD, 100));
    }

    @Test
    @DisplayName("Should throw exception for negative room price")
    void shouldThrowForNegativeRoomPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> service.setRoom(1, RoomType.STANDARD, -100));
    }

    // ==================== User Tests ====================

    @Test
    @DisplayName("Should create a user successfully")
    void shouldCreateUser() {
        service.setUser(1, 5000);
        assertEquals(1, service.getUsers().size());
        assertEquals(5000, service.getUsers().get(0).getBalance());
    }

    @Test
    @DisplayName("Should update existing user balance")
    void shouldUpdateExistingUserBalance() {
        service.setUser(1, 5000);
        service.setUser(1, 10000);
        
        assertEquals(1, service.getUsers().size());
        assertEquals(10000, service.getUsers().get(0).getBalance());
    }

    @Test
    @DisplayName("Should throw exception for negative balance")
    void shouldThrowForNegativeBalance() {
        assertThrows(IllegalArgumentException.class,
                () -> service.setUser(1, -100));
    }

    @Test
    @DisplayName("Should throw exception for negative user ID")
    void shouldThrowForNegativeUserId() {
        assertThrows(IllegalArgumentException.class,
                () -> service.setUser(-1, 5000));
    }

    // ==================== Booking Tests ====================

    @Test
    @DisplayName("Should book room successfully")
    void shouldBookRoomSuccessfully() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setUser(1, 5000);
        
        LocalDate checkIn = LocalDate.of(2026, 1, 1);
        LocalDate checkOut = LocalDate.of(2026, 1, 3);
        
        service.bookRoom(1, 1, checkIn, checkOut);
        
        assertEquals(1, service.getBookings().size());
    }

    @Test
    @DisplayName("Should deduct correct amount from user balance")
    void shouldDeductCorrectAmountFromBalance() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setUser(1, 5000);
        
        LocalDate checkIn = LocalDate.of(2026, 1, 1);
        LocalDate checkOut = LocalDate.of(2026, 1, 3); // 2 nights
        
        service.bookRoom(1, 1, checkIn, checkOut);
        
        // 2 nights * 100 = 200, so balance should be 5000 - 200 = 4800
        assertEquals(4800, service.getUsers().get(0).getBalance());
    }

    @Test
    @DisplayName("Should prevent double booking for same dates")
    void shouldPreventDoubleBookingForSameDates() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setUser(1, 5000);
        service.setUser(2, 5000);
        
        LocalDate checkIn = LocalDate.of(2026, 1, 1);
        LocalDate checkOut = LocalDate.of(2026, 1, 3);
        
        service.bookRoom(1, 1, checkIn, checkOut);
        service.bookRoom(2, 1, checkIn, checkOut); // Same room, same dates - should fail
        
        assertEquals(1, service.getBookings().size());
    }

    @Test
    @DisplayName("Should prevent booking with overlapping dates")
    void shouldPreventOverlappingDatesBooking() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setUser(1, 5000);
        service.setUser(2, 5000);
        
        service.bookRoom(1, 1, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 5));
        service.bookRoom(2, 1, LocalDate.of(2026, 1, 3), LocalDate.of(2026, 1, 7)); // Overlaps
        
        assertEquals(1, service.getBookings().size());
    }

    @Test
    @DisplayName("Should allow booking when checkout equals next check-in")
    void shouldAllowConsecutiveBookings() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setUser(1, 5000);
        service.setUser(2, 5000);
        
        service.bookRoom(1, 1, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 3));
        service.bookRoom(2, 1, LocalDate.of(2026, 1, 3), LocalDate.of(2026, 1, 5)); // Starts when first ends
        
        assertEquals(2, service.getBookings().size());
    }

    @Test
    @DisplayName("Should fail booking when check-in is after check-out")
    void shouldFailWhenCheckInAfterCheckOut() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setUser(1, 5000);
        
        service.bookRoom(1, 1, LocalDate.of(2026, 1, 5), LocalDate.of(2026, 1, 1));
        
        assertEquals(0, service.getBookings().size());
    }

    @Test
    @DisplayName("Should fail booking with insufficient balance")
    void shouldFailWithInsufficientBalance() {
        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setUser(1, 500); // Only 500 balance
        
        service.bookRoom(1, 1, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 3)); // Costs 2000
        
        assertEquals(0, service.getBookings().size());
    }

    @Test
    @DisplayName("Should fail booking for non-existent user")
    void shouldFailForNonExistentUser() {
        service.setRoom(1, RoomType.STANDARD, 100);
        
        service.bookRoom(999, 1, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 3));
        
        assertEquals(0, service.getBookings().size());
    }

    @Test
    @DisplayName("Should fail booking for non-existent room")
    void shouldFailForNonExistentRoom() {
        service.setUser(1, 5000);
        
        service.bookRoom(1, 999, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 3));
        
        assertEquals(0, service.getBookings().size());
    }

    // ==================== Multiple Bookings Tests ====================

    @Test
    @DisplayName("Should allow same user to book different rooms")
    void shouldAllowSameUserToBookDifferentRooms() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setRoom(2, RoomType.JUNIOR, 200);
        service.setUser(1, 10000);
        
        service.bookRoom(1, 1, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 3));
        service.bookRoom(1, 2, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 3));
        
        assertEquals(2, service.getBookings().size());
    }

    @Test
    @DisplayName("Should allow different users to book same room for different dates")
    void shouldAllowDifferentUsersForDifferentDates() {
        service.setRoom(1, RoomType.STANDARD, 100);
        service.setUser(1, 5000);
        service.setUser(2, 5000);
        
        service.bookRoom(1, 1, LocalDate.of(2026, 1, 1), LocalDate.of(2026, 1, 3));
        service.bookRoom(2, 1, LocalDate.of(2026, 1, 10), LocalDate.of(2026, 1, 12));
        
        assertEquals(2, service.getBookings().size());
    }
}