package com.hotel.entities;

import com.hotel.enums.RoomType;

public class Room {
    private int number;
    private int pricePerNight;
    private RoomType roomType;

    public Room(int number, RoomType roomType,int pricePerNight) {
        this.number = number;
        this.roomType = roomType;
        this.pricePerNight = pricePerNight;
    }

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public int getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(int pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public RoomType getRoomType() {
        return roomType;
    }

    public void setRoomType(RoomType roomType) {
        this.roomType = roomType;
    }

    @Override
    public String toString() {
        return "Room{" +
                "number=" + number +
                ", pricePerNight=" + pricePerNight +
                ", roomType=" + roomType +
                '}';
    }
}
