package com.booking.rooms;


public class Room {
    private long id;
    private String name;
    private int capacity;
    private String location;
    private boolean available;


    public Room(long id, String name, int capacity, String location, boolean available) {
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.location = location;
        this.available = available;
    }
    public Room(String name, int capacity, String location) {
        this.name = name;
        this.capacity = capacity;
        this.location = location;
    }


    public long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public int getCapacity() {
        return capacity;
    }
    public String getLocation() {
        return location;
    }
    public boolean getAvailable() {
        return available;
    }


    @Override 
    public String toString() {
        return "Room{" +
        "id=" + id +
        ", name=" + name +
        ", capacity=" + capacity +
        ", location=" + location + 
        ", available=" + available +
        '}';
    }
}