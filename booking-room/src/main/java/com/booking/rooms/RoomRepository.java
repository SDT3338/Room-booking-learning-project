package com.booking.rooms;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import javax.sql.DataSource;
import org.springframework.stereotype.Repository;

@Repository
public class RoomRepository {
    private final DataSource dataSource;
    private static final Logger logger = LoggerFactory.getLogger(RoomRepository.class);


    public RoomRepository(DataSource dataSource) {
        this.dataSource = dataSource;
    }


    public boolean addRoom(String name, int capacity, String location) throws SQLException {
        RoomValidator.validateRoomName(name);
        RoomValidator.validateLocation(location);
        RoomValidator.validateCapacity(capacity);
        String sql = "INSERT INTO rooms (name, capacity, location) VALUES(?, ?, ?)";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, capacity);
            statement.setString(3, location);
            
            int rows = statement.executeUpdate();
             logger.info("Добавление в базу данных произошло успешно: {}", name);
             return rows > 0;
        }
    }


    public List<Room> getAllRooms() throws SQLException {
        List<Room> rooms = new ArrayList<>();
        String sql = "SELECT * FROM rooms";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()) {
                while(resultSet.next()) {
                    long id = resultSet.getLong("id");
                    String name = resultSet.getString("name");
                    int capacity = resultSet.getInt("capacity");
                    String location = resultSet.getString("location");
                    boolean available = resultSet.getBoolean("available");
                    Room room = new Room(id, name, capacity, location, available);
                    rooms.add(room);
                }
            }
        return rooms;
    }


    public Room getRoomById(long id) throws SQLException {
        String sql = "SELECT id, name, capacity, location, available FROM rooms WHERE id = ?";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try(ResultSet resultSet = statement.executeQuery()) {
                if(resultSet.next()) {
                    long roomId = resultSet.getLong("id");
                    String name = resultSet.getString("name");
                    int capacity = resultSet.getInt("capacity");
                    String location = resultSet.getString("location");
                    boolean available = resultSet.getBoolean("available");


                    return new Room(roomId, name, capacity, location, available);
                }
            }
        }
        return null;
    }


    public boolean updateRoom(long id, String name, int capacity, String location, boolean available) throws SQLException {
        RoomValidator.validateRoomName(name);
        RoomValidator.validateLocation(location);
        RoomValidator.validateCapacity(capacity);
        String sql = "UPDATE rooms SET name = ?, capacity = ?, location = ?, available = ? WHERE id = ?";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            statement.setInt(2, capacity);
            statement.setString(3, location);
            statement.setBoolean(4, available);
            statement.setLong(5, id);


            int rows = statement.executeUpdate();


            return rows > 0;
        }
    }


    public boolean deleteRoom(long id) throws SQLException {
        String sql = "DELETE FROM rooms WHERE id = ?";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);


            int rows = statement.executeUpdate();
           return rows > 0;
        }
    }


    public Room getRoomByName(String name) throws SQLException {
        String sql = "SELECT * FROM rooms WHERE name = ?";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, name);
            try(ResultSet resultSet = statement.executeQuery()) {
                if(resultSet.next()) {
                    long id = resultSet.getLong("id");
                    String name_users = resultSet.getString("name");
                    int capacity = resultSet.getInt("capacity");
                    String location = resultSet.getString("location");
                    Boolean available = resultSet.getBoolean("available");


                    return new Room(id, name_users, capacity, location, available);
                }
            }
        }
        return null;
    }


    public boolean existsById(long id) throws SQLException {
        String sql = "SELECT EXISTS(SELECT 1 FROM rooms WHERE id = ?);";
        try(Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, id);
            try(ResultSet resultSet = statement.executeQuery()) {
                resultSet.next();
                return resultSet.getBoolean(1);
            }
        }
    }
}