package com.booking.bookings;


import java.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class BookingValidator {
    private static final Logger logger = LoggerFactory.getLogger(BookingValidator.class);
    public static void validateTime(LocalDateTime startTime, LocalDateTime endTime) {
        if(startTime == null || endTime == null) {
            logger.warn("Введено неккоректное пустое время бронирования");
            throw new IllegalArgumentException("Введено пустое время бронирования");
        }
        if(!endTime.isAfter(startTime)) {
            logger.warn("Введено неккоректное время бронирования");
            throw new IllegalArgumentException("Введеное неверное время бронирования");
        }
    }


    public static void validateIds(long userId, long roomId) {
        if(userId <= 0 || roomId <= 0) {
            logger.warn("Введены неккоректные id комнаты или пользователя");
            throw new IllegalArgumentException("Ошибка в вводе id комнаты или пользователя");
        }
    }
}