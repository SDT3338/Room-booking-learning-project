package com.booking.rooms;

public record RoomUpdateRequest(
    String name,
    int capacity,
    String location,
    boolean available
) {}
