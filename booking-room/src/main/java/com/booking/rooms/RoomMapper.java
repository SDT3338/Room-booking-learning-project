package com.booking.rooms;

public class RoomMapper {
    public static RoomResponce toResponce(Room room) {
        return new RoomResponce(
            room.getId(),
            room.getName(),
            room.getCapacity(),
            room.getLocation(),
            room.getAvailable()
        );
    }

    public static Room toEntity(RoomRequest roomRequest) {
        return new Room(
            roomRequest.name(),
            roomRequest.capacity(),
            roomRequest.location()
        );
    }
}
