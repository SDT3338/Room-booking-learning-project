package com.booking.rooms;

import java.sql.SQLException;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @GetMapping("/id/{id}")
    public RoomResponce getRoomById(@PathVariable long id) throws SQLException {
        Room room = roomService.getRoomById(id);
        return RoomMapper.toResponce(room);
    }

    @GetMapping("/name/{name}")
    public RoomResponce getRoomByName(@PathVariable String name) throws SQLException {
        Room room = roomService.getRoomByName(name);
        return RoomMapper.toResponce(room);
    }

    @GetMapping
    public List<RoomResponce> getAllRooms() throws SQLException {
        return roomService.getAllRooms()
            .stream()
            .map(RoomMapper::toResponce)
            .toList();
    }

    @PutMapping("/{id}")
    public boolean updateRoom(@PathVariable long id, @RequestBody RoomUpdateRequest request) throws SQLException {
        return roomService.updateRoom(id, request.name(), request.capacity(), request.location(), request.available());
    }
    @PostMapping
    public boolean addRoom(@RequestBody RoomRequest request) throws SQLException {
        Room room = RoomMapper.toEntity(request);
        return roomService.addRoom(room.getName(), room.getCapacity(), room.getLocation());
    }

    @DeleteMapping("/{id}")
    public boolean deleteRoom(@PathVariable long id) throws SQLException {
        return roomService.deleteRoom(id);
    }
}
