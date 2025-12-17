package com.hotel;

import com.hotel.enums.RoomType;
import com.hotel.service.Service;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        try {
            Service service = new Service();

            service.setRoom(1, RoomType.STANDARD, 1000);
            service.setRoom(2, RoomType.JUNIOR, 2000);
            service.setRoom(3, RoomType.SUITE, 3000);

            service.setUser(1, 5000);
            service.setUser(2, 10000);

            // Using LocalDate instead of deprecated Date
            service.bookRoom(1, 2, LocalDate.of(2026, 6, 30), LocalDate.of(2026, 7, 7));
            service.bookRoom(1, 2, LocalDate.of(2026, 7, 7), LocalDate.of(2026, 6, 30)); // Invalid: check-in after check-out
            service.bookRoom(1, 1, LocalDate.of(2026, 7, 7), LocalDate.of(2026, 7, 8));
            service.bookRoom(2, 1, LocalDate.of(2026, 7, 7), LocalDate.of(2026, 7, 9)); // Should fail: room 1 already booked
            service.bookRoom(2, 3, LocalDate.of(2026, 7, 7), LocalDate.of(2026, 7, 8));

            service.setRoom(1, RoomType.SUITE, 10000);

            System.out.println();
            service.printAll();
            System.out.println();
            service.printAllUsers();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}