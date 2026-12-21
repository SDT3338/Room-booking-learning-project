package com.booking.bookings;


import java.sql.SQLException;
import java.util.List;
import org.springframework.stereotype.*;;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;


    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }


    public BookingResponse getBookingById(long id) throws SQLException {
        Booking booking = bookingRepository.getBookingById(id);
        if(booking == null) {
            throw new IllegalArgumentException("Бронирование не найдено.");
        }
       return BookingMapper.toResponse(booking);
    }


    public List<BookingResponse> getAllBookings() throws SQLException {
        List <Booking> bookings = bookingRepository.getAllBookings();
        return BookingMapper.toResponseList(bookings);
    }


    public boolean createBooking(BookingRequest request) throws SQLException {
        BookingValidator.validateTime(request.startTime(), request.endTime());
        BookingValidator.validateIds(request.userId(), request.roomId());
        boolean booking = bookingRepository.addBooking(request.userId(), request.roomId(), request.startTime(), request.endTime());
        return booking;
    }


    public boolean updateBookingStatus(long id, UpdateBookingStatus request) throws SQLException {
        if(request == null) {
            throw new IllegalArgumentException("Не введен статус бронирования");
        }
        if(request.status() == null) {
            throw new IllegalArgumentException("Неверный статус бронирования");
        }
        boolean result = bookingRepository.updateBookingStatus(id, request.status());
        return result;
    }


    public boolean deleteBooking(long id) throws SQLException {
        boolean result = bookingRepository.deleteBooking(id);
        return result;
    }
}