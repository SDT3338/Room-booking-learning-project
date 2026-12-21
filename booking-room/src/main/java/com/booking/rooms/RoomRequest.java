package com.booking.rooms;

public record RoomRequest(
    String name,
    int capacity,
    String location
) {}