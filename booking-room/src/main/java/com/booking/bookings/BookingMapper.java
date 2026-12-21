package com.booking.bookings;


import java.util.List;


public class BookingMapper {
    public static BookingResponse toResponse(Booking booking) {
        return new BookingResponse(
            booking.getId(),
            booking.getUserId(),
            booking.getRoomId(),
            booking.getStartTime(),
            booking.getEndTime(),
            booking.getStatus()
        );
    }


    public static List<BookingResponse> toResponseList(List<Booking> bookings) {
        return bookings.stream()
            .map(BookingMapper::toResponse)
            .toList();
    }
}