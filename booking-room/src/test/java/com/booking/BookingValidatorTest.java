package com.booking;

import org.junit.Test;
import java.time.LocalDateTime;

import static org.junit.Assert.assertThrows;
import com.booking.bookings.BookingValidator;

public class BookingValidatorTest {


    @Test
    public void validateTimeWithCorrectTime() {
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 1, 10, 0);
        LocalDateTime endTime = LocalDateTime.of(2026, 12, 1, 12, 0);

        BookingValidator.validateTime(startTime, endTime);
    }

    @Test
    public void validateTimeWithNullStartTime() {
        LocalDateTime endTime = LocalDateTime.of(2026, 12, 1, 12, 0);

        assertThrows(
            IllegalArgumentException.class,
            () -> BookingValidator.validateTime(null, endTime)
        );
    }

    @Test
    public void validateTimeWithNullEndTime() {
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 1, 10, 0);

        assertThrows(
            IllegalArgumentException.class,
            () -> BookingValidator.validateTime(startTime, null)
        );
    }

    @Test
    public void validateTimeWhenStartIsAfterEnd() {
        LocalDateTime startTime = LocalDateTime.of(2026, 12, 1, 12, 0);
        LocalDateTime endTime = LocalDateTime.of(2026, 12, 1, 10, 0);

        assertThrows(
            IllegalArgumentException.class,
            () -> BookingValidator.validateTime(startTime, endTime)
        );
    }

    @Test
    public void validateTimeWhenStartEqualsEnd() {
        LocalDateTime time = LocalDateTime.of(2026, 12, 1, 10, 0);

        assertThrows(
            IllegalArgumentException.class,
            () -> BookingValidator.validateTime(time, time)
        );
    }


    @Test
    public void validateIdsWithCorrectIds() {
        BookingValidator.validateIds(1, 1);
    }

    @Test
    public void validateIdsWithInvalidUserId() {
        assertThrows(
            IllegalArgumentException.class,
            () -> BookingValidator.validateIds(0, 1)
        );
    }

    @Test
    public void validateIdsWithInvalidRoomId() {
        assertThrows(
            IllegalArgumentException.class,
            () -> BookingValidator.validateIds(1, 0)
        );
    }

    @Test
    public void validateIdsWithBothInvalidIds() {
        assertThrows(
            IllegalArgumentException.class,
            () -> BookingValidator.validateIds(-1, -1)
        );
    }
}