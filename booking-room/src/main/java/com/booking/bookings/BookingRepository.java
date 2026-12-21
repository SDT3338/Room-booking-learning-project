package com.booking.bookings;


import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import org.slf4j.LoggerFactory;
import com.booking.rooms.RoomRepository;
import com.booking.users.UserRepository;
import java.sql.Connection;
import org.slf4j.Logger;
import java.sql.Timestamp;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import javax.sql.DataSource;
import org.springframework.stereotype.Repository;

@Repository
public class BookingRepository {
    private final DataSource dataSource;
    private static final Logger logger = LoggerFactory.getLogger(BookingRepository.class);
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;


    public BookingRepository(DataSource dataSource, UserRepository userRepository, RoomRepository roomRepository) {
        this.dataSource = dataSource;
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
    }


    public boolean addBooking(long userId, long roomId, LocalDateTime startTime, LocalDateTime endTime) throws SQLException {
        BookingValidator.validateTime(startTime, endTime);
        BookingValidator.validateIds(userId, roomId);
        if(!userRepository.existsById(userId)) {
            return false;
        }
        if(!roomRepository.existsById(roomId)) {
            return false;
        }
        if(!isRoomAvailable(roomId, startTime, endTime)) {
            return false;
        }
        String sql = "INSERT INTO bookings (user_id, room_id, start_time, end_time, status) VALUES(?, ?, ?, ?, ?)";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, userId);
            statement.setLong(2, roomId);
            statement.setTimestamp(3, Timestamp.valueOf(startTime));
            statement.setTimestamp(4, Timestamp.valueOf(endTime));
            statement.setString(5, BookingStatus.PENDING.name());


            int rows = statement.executeUpdate();
            logger.info("Добавление в базу данных произошло успешно: {}", roomId);
            return rows > 0;
        }
    }
    
    public Booking getBookingById(long id) throws SQLException {
        String sql = "SELECT * FROM bookings WHERE id = ?";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try(ResultSet resultSet = statement.executeQuery()) {
                if(resultSet.next()) {
                    long id_book = resultSet.getLong("id");
                    long userId = resultSet.getLong("user_id");
                    long roomId = resultSet.getLong("room_id");
                    LocalDateTime startTime = resultSet.getTimestamp("start_time").toLocalDateTime();
                    LocalDateTime endTime = resultSet.getTimestamp("end_time").toLocalDateTime();
                    BookingStatus status = BookingStatus.valueOf(resultSet.getString("status"));


                    return new Booking(id_book, userId, roomId, startTime, endTime, status);
                }
            }
        }
        return null;
    }


    public List<Booking> getAllBookings() throws SQLException {
        List<Booking> bookings = new ArrayList<>();
        String sql = "SELECT * FROM bookings";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()) {
                while(resultSet.next()) {
                    long id = resultSet.getLong("id");
                    long userId = resultSet.getLong("user_id");
                    long roomId = resultSet.getLong("room_id");
                    LocalDateTime startTime = resultSet.getTimestamp("start_time").toLocalDateTime();
                    LocalDateTime endTime = resultSet.getTimestamp("end_time").toLocalDateTime();
                    BookingStatus status = BookingStatus.valueOf(resultSet.getString("status"));


                    Booking booking = new Booking(id, userId, roomId, startTime, endTime, status);


                    bookings.add(booking);
                }
            }
        return bookings;
    }


    public boolean updateBookingStatus(long id, BookingStatus status) throws SQLException {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, status.name());
            statement.setLong(2, id);


            int rows = statement.executeUpdate();


            return rows > 0;
        }
    }


    public boolean deleteBooking(long id) throws SQLException {
        String sql = "DELETE * FROM bookings WHERE id = ?";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);


            int rows = statement.executeUpdate();


            return rows > 0;
        }
    }


    public boolean isRoomAvailable(long roomId, LocalDateTime startTime, LocalDateTime endTime) throws SQLException {
        String sql = "SELECT COUNT(*) FROM bookings WHERE room_id = ? AND start_time < ? AND end_time > ? AND status IN('PENDING', 'CONFIRMED')";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, roomId);
            statement.setTimestamp(2, Timestamp.valueOf(endTime));
            statement.setTimestamp(3, Timestamp.valueOf(startTime));
            try(ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                int count = resultSet.getInt(1);
                return count == 0;
            }
        }
    }
}