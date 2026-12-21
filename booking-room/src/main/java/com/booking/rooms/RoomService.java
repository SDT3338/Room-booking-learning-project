package com.booking.rooms;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RoomService {
    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public boolean addRoom(String name, int capacity, String location) throws SQLException {
        RoomValidator.validateCapacity(capacity);
        RoomValidator.validateLocation(location);
        RoomValidator.validateRoomName(name);
        return roomRepository.addRoom(name, capacity, location);
    }

    public List<Room> getAllRooms() throws SQLException {
        return roomRepository.getAllRooms();
    }

    public Room getRoomById(long id) throws SQLException {
        Room room = roomRepository.getRoomById(id);
        if(room == null) {
            throw new IllegalArgumentException("Неверный введеный id комнаты");
        }
        return room;
    }

    public boolean updateRoom(long id, String name, int capacity, String location, boolean available) throws SQLException {
        RoomValidator.validateCapacity(capacity);
        RoomValidator.validateLocation(location);
        RoomValidator.validateRoomName(name);
        return roomRepository.updateRoom(id, name, capacity, location, available);
    }

    public boolean deleteRoom(long id) throws SQLException {
        return roomRepository.deleteRoom(id);
    }

    public Room getRoomByName(String name) throws SQLException {
        RoomValidator.validateRoomName(name);
        Room room = roomRepository.getRoomByName(name);
        if(room == null) {
            throw new IllegalArgumentException("Неверный введеное имя комнаты");
        }
        return room;
    }
}
