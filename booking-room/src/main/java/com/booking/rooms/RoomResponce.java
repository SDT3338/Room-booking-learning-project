package com.booking.rooms;

public record RoomResponce(
    long id,
    String name,
    int capacity,
    String location,
    boolean available
) {}
