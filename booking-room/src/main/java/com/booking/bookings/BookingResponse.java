package com.booking.bookings;

import java.time.LocalDateTime;

public record BookingResponse(
    long id,
    long userId,
    long roomId,
    LocalDateTime startTime,
    LocalDateTime endTime,
    BookingStatus status
) {}

