package com.hotel.entities;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {
    private static int bookingCounter = 1;

    private int id;
    private User user;
    private Room room;
    private LocalDate checkIn;
    private LocalDate checkOut;

    private int nights;

    public Booking(User user, Room room, LocalDate checkIn, LocalDate checkOut) {
        this.id = bookingCounter++;
        this.user = user;
        this.room = room;
        this.checkOut = checkOut;
        this.checkIn = checkIn;

        this.nights = (int) Math.max(1, ChronoUnit.DAYS.between(checkIn, checkOut));
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Room getRoom() {
        return room;
    }

    public LocalDate getcheckIn() {
        return checkIn;
    }

    public LocalDate getcheckOut() {
        return checkOut;
    }

    public int getNights() {
        return nights;
    }

    public int getTotalCost() {
        return nights * room.getPricePerNight();
    }

    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", user=" + user.toString() +
                ", room=" + room.toString() +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", nights=" + nights +
                '}';
    }
}