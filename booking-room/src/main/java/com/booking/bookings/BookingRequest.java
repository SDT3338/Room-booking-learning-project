package com.booking.bookings;


import java.time.LocalDateTime;


public record BookingRequest(
    long userId,
    long roomId,
    LocalDateTime startTime,
    LocalDateTime endTime
) {}