package com.hotel.model;

public class Room {
    private int id;
    private String roomType;
    private double price;
    private boolean available;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
