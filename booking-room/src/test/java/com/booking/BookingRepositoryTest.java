package com.booking;

import com.booking.bookings.Booking;
import com.booking.bookings.BookingRepository;
import com.booking.bookings.BookingStatus;
import com.booking.rooms.RoomRepository;
import com.booking.users.UserRepository;

import io.github.cdimascio.dotenv.Dotenv;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.Assert.*;

public class BookingRepositoryTest {

    private Connection connection;
    private BookingRepository bookingRepository;
    private UserRepository userRepository;
    private RoomRepository roomRepository;

    private long userId;
    private long roomId;

    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @Before
    public void setUp() throws Exception {
        Dotenv dotenv = Dotenv.load();

        connection = DriverManager.getConnection(
                dotenv.get("DB_URL"),
                dotenv.get("DB_USERNAME"),
                dotenv.get("DB_PASSWORD")
        );

        userRepository = new UserRepository(connection);
        roomRepository = new RoomRepository(connection);

        bookingRepository = new BookingRepository(
                connection,
                userRepository,
                roomRepository
        );

        String unique = UUID.randomUUID().toString();

        String userSql = """
                INSERT INTO users (name, email)
                VALUES (?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(
                userSql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, "Test User");
            statement.setString(2, unique + "@test.com");
            statement.executeUpdate();

            try (ResultSet resultSet = statement.getGeneratedKeys()) {
                resultSet.next();
                userId = resultSet.getLong(1);
            }
        }

        String roomSql = """
                INSERT INTO rooms (name, capacity, location)
                VALUES (?, ?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(
                roomSql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, "Test Room " + unique);
            statement.setInt(2, 10);
            statement.setString(3, "Test Location");
            statement.executeUpdate();

            try (ResultSet resultSet = statement.getGeneratedKeys()) {
                resultSet.next();
                roomId = resultSet.getLong(1);
            }
        }

        startTime = LocalDateTime.now()
                .plusDays(7)
                .withMinute(0)
                .withSecond(0)
                .withNano(0);

        endTime = startTime.plusHours(2);
    }

    @Test
    public void addBookingWithCorrectValues() throws Exception {
        boolean result = bookingRepository.addBooking(
                userId, roomId, startTime, endTime
        );

        assertTrue(result);
    }

    @Test
    public void addBookingWhenTimeSlotIsOccupied() throws Exception {
        assertTrue(bookingRepository.addBooking(
                userId, roomId, startTime, endTime
        ));

        boolean result = bookingRepository.addBooking(
                userId,
                roomId,
                startTime.plusMinutes(30),
                endTime.plusMinutes(30)
        );

        assertFalse(result);
    }

    @Test
    public void addBookingWithNonexistentUser() throws Exception {
        boolean result = bookingRepository.addBooking(
                Long.MAX_VALUE,
                roomId,
                startTime,
                endTime
        );

        assertFalse(result);
    }

    @Test
    public void addBookingWithNonexistentRoom() throws Exception {
        boolean result = bookingRepository.addBooking(
                userId,
                Long.MAX_VALUE,
                startTime,
                endTime
        );

        assertFalse(result);
    }

    @Test(expected = IllegalArgumentException.class)
    public void addBookingWithInvalidTime() throws Exception {
        bookingRepository.addBooking(
                userId,
                roomId,
                endTime,
                startTime
        );
    }

    @Test
    public void getBookingByIdWithExistingId() throws Exception {
        long id = insertBooking(startTime, endTime);

        Booking booking = bookingRepository.getBookingById(id);

        assertNotNull(booking);
        assertEquals(id, booking.getId());
        assertEquals(userId, booking.getUserId());
        assertEquals(roomId, booking.getRoomId());
    }

    @Test
    public void getBookingByIdWithNonexistentId() throws Exception {
        Booking booking = bookingRepository.getBookingById(Long.MAX_VALUE);

        assertNull(booking);
    }

    @Test
    public void getAllBookingsReturnsBookings() throws Exception {
        assertTrue(bookingRepository.addBooking(
                userId, roomId, startTime, endTime
        ));

        List<Booking> bookings = bookingRepository.getAllBookings();

        assertNotNull(bookings);
        assertTrue(bookings.stream().anyMatch(
                booking -> booking.getUserId() == userId
                        && booking.getRoomId() == roomId
        ));
    }

    @Test
    public void updateBookingStatusWithExistingId() throws Exception {
        long id = insertBooking(startTime, endTime);

        boolean result = bookingRepository.updateBookingStatus(
                id, BookingStatus.CONFIRMED
        );

        assertTrue(result);

        Booking booking = bookingRepository.getBookingById(id);

        assertNotNull(booking);
        assertEquals(BookingStatus.CONFIRMED, booking.getStatus());
    }

    @Test
    public void updateBookingStatusWithNonexistentId() throws Exception {
        boolean result = bookingRepository.updateBookingStatus(
                Long.MAX_VALUE, BookingStatus.CONFIRMED
        );

        assertFalse(result);
    }

    @Test
    public void deleteBookingWithExistingId() throws Exception {
        long id = insertBooking(startTime, endTime);

        boolean result = bookingRepository.deleteBooking(id);

        assertTrue(result);
        assertNull(bookingRepository.getBookingById(id));
    }

    @Test
    public void deleteBookingWithNonexistentId() throws Exception {
        boolean result = bookingRepository.deleteBooking(Long.MAX_VALUE);

        assertFalse(result);
    }

    @Test
    public void isRoomAvailableWhenTimeSlotIsFree() throws Exception {
        boolean result = bookingRepository.isRoomAvailable(
                roomId, startTime, endTime
        );

        assertTrue(result);
    }

    @Test
    public void isRoomAvailableWhenTimeSlotIsOccupied() throws Exception {
        assertTrue(bookingRepository.addBooking(
                userId, roomId, startTime, endTime
        ));

        boolean result = bookingRepository.isRoomAvailable(
                roomId,
                startTime.plusMinutes(30),
                endTime.plusMinutes(30)
        );

        assertFalse(result);
    }

    @Test
    public void isRoomAvailableAfterBookingIsCancelled() throws Exception {
        long id = insertBooking(startTime, endTime);

        assertTrue(bookingRepository.updateBookingStatus(
                id, BookingStatus.CANCELLED
        ));

        boolean result = bookingRepository.isRoomAvailable(
                roomId, startTime, endTime
        );

        assertTrue(result);
    }

    private long insertBooking(
            LocalDateTime start,
            LocalDateTime end
    ) throws Exception {

        String sql = """
        INSERT INTO bookings
                (user_id, room_id, start_time, end_time, status)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setLong(1, userId);
            statement.setLong(2, roomId);
            statement.setTimestamp(3, java.sql.Timestamp.valueOf(start));
            statement.setTimestamp(4, java.sql.Timestamp.valueOf(end));
            statement.setString(5, BookingStatus.PENDING.name());

            statement.executeUpdate();

            try (ResultSet resultSet = statement.getGeneratedKeys()) {
                resultSet.next();
                return resultSet.getLong(1);
            }
        }
    }

    @After
    public void tearDown() throws Exception {
        if (connection == null || connection.isClosed()) {
            return;
        }

        if (userId > 0 && roomId > 0) {
            String sql = """
                    DELETE FROM bookings
                    WHERE user_id = ? OR room_id = ?
                    """;

            try (PreparedStatement statement =
                         connection.prepareStatement(sql)) {

                statement.setLong(1, userId);
                statement.setLong(2, roomId);
                statement.executeUpdate();
            }
        }

        if (roomId > 0) {
            try (PreparedStatement statement =
                         connection.prepareStatement(
                                 "DELETE FROM rooms WHERE id = ?")) {

                statement.setLong(1, roomId);
                statement.executeUpdate();
            }
        }

        if (userId > 0) {
            try (PreparedStatement statement =
                         connection.prepareStatement(
                                 "DELETE FROM users WHERE id = ?")) {

                statement.setLong(1, userId);
                statement.executeUpdate();
            }
        }

        connection.close();
    }
}