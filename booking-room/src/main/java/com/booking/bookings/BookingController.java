package com.booking.bookings;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<BookingResponse> getAllBookings() throws SQLException {
        return bookingService.getAllBookings();
    }

    @GetMapping("/{id}")
    public BookingResponse getBookingById(@PathVariable long id) throws SQLException {
        return bookingService.getBookingById(id);
    }

    @PostMapping
    public boolean createBooking(@RequestBody BookingRequest request) throws SQLException {
        return bookingService.createBooking(request);
    }

    @PatchMapping("/{id}")
    public boolean updateBookingStatus(@PathVariable long id, @RequestBody UpdateBookingStatus request) throws SQLException {
        return bookingService.updateBookingStatus(id, request);
    }

    @DeleteMapping("/{id}")
    public boolean deleteBooking(@PathVariable long id) throws SQLException {
        return bookingService.deleteBooking(id);
    }
}
