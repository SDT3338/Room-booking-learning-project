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
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@Tag(
    name = "Rooms",
    description = "Управление комнатами"
)
@RestController
@RequestMapping("/rooms")
public class RoomController {
    private final RoomService roomService;

    public RoomController(RoomService roomService) {
        this.roomService = roomService;
    }

    @Operation(
        summary = "Получить комнату по id",
        description = "Получаем информацию о комнате по id"
    )
    @GetMapping("/id/{id}")
    public RoomResponce getRoomById(@PathVariable long id) throws SQLException {
        Room room = roomService.getRoomById(id);
        return RoomMapper.toResponce(room);
    }

    @Operation(
        summary = "Получить комнату по названию",
        description = "Получаем информацию о комнате по названию"
    )
    @GetMapping("/name/{name}")
    public RoomResponce getRoomByName(@PathVariable String name) throws SQLException {
        Room room = roomService.getRoomByName(name);
        return RoomMapper.toResponce(room);
    }

    @Operation(
        summary = "Получить список комнат",
        description = "Получаем полный список комнат"
    )
    @GetMapping
    public List<RoomResponce> getAllRooms() throws SQLException {
        return roomService.getAllRooms()
            .stream()
            .map(RoomMapper::toResponce)
            .toList();
    }

    @Operation(
        summary = "Обновить информацию о комнате по id",
        description = "Обновляем информацию о комнате по id"
    )
    @PutMapping("/{id}")
    public boolean updateRoom(@PathVariable long id, @RequestBody RoomUpdateRequest request) throws SQLException {
        return roomService.updateRoom(id, request.name(), request.capacity(), request.location(), request.available());
    }

    @Operation(
        summary = "Добавить новую комнату",
        description = "Добавляем новую комнату"
    )
    @PostMapping
    public boolean addRoom(@RequestBody RoomRequest request) throws SQLException {
        Room room = RoomMapper.toEntity(request);
        return roomService.addRoom(room.getName(), room.getCapacity(), room.getLocation());
    }

    @Operation(
        summary = "Удалить комнату по id",
        description = "Удаляем комнату по id"
    )
    @DeleteMapping("/{id}")
    public boolean deleteRoom(@PathVariable long id) throws SQLException {
        return roomService.deleteRoom(id);
    }
}
