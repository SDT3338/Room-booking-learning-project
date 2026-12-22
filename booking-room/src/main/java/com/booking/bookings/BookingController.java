package com.booking.bookings;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.sql.SQLException;
import java.util.List;

@Tag(
    name = "bookings",
    description = "Управление бронированиями"
)
@RestController
@RequestMapping("/bookings")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @Operation(
        summary = "Получить полный список бронирований",
        description = "Получаем полный список бронирований"
    )
    @GetMapping
    public List<BookingResponse> getAllBookings() throws SQLException {
        return bookingService.getAllBookings();
    }

    @Operation(
        summary = "Получить комнату по id",
        description = "Получаем комнату по id"
    )
    @GetMapping("/{id}")
    public BookingResponse getBookingById(@PathVariable long id) throws SQLException {
        return bookingService.getBookingById(id);
    }

    @Operation(
        summary = "Создать новое бронирование",
        description = "Создается новое бронирование"
    )
    @PostMapping
    public boolean createBooking(@RequestBody BookingRequest request) throws SQLException {
        return bookingService.createBooking(request);
    }

    @Operation(
        summary = "Обновить бронирование по id",
        description = "Обновляется бронирование по id"
    )
    @PatchMapping("/{id}")
    public boolean updateBookingStatus(@PathVariable long id, @RequestBody UpdateBookingStatus request) throws SQLException {
        return bookingService.updateBookingStatus(id, request);
    }

    @Operation(
        summary = "Удалить бронирование по id",
        description = "Удаляем бронирование по id"
    )
    @DeleteMapping("/{id}")
    public boolean deleteBooking(@PathVariable long id) throws SQLException {
        return bookingService.deleteBooking(id);
    }
}
