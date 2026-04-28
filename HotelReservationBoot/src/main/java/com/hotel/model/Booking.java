package com.hotel.model;

public class Booking {
    private int id;
    private int customerId;
    private int roomId;
    private int days;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public int getRoomId() { return roomId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }
    public int getDays() { return days; }
    public void setDays(int days) { this.days = days; }
}
