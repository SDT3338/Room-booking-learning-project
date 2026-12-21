package com.booking.rooms;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



public class RoomValidator {
    public static final Logger logger = LoggerFactory.getLogger(RoomValidator.class);


    public static void validateRoomName(String name) {
        if(name.isBlank() || name == null) {
            logger.warn("Получено пустое название аудитории");
            throw new IllegalArgumentException("Неверное введеное название аудитории");
        }
    }


    public static void validateLocation(String location) {
        if(location.isBlank() || location == null) {
            logger.warn("Получено пустое место аудитории");
            throw new IllegalArgumentException("Неверное введеная локация аудитории");
        }
    }


    public static void validateCapacity(int capacity) {
        if(capacity <= 0) {
            logger.warn("Получена неккореткная вместимость аудитории");
            throw new IllegalArgumentException("Неверно введеная вместимость аудитории");
        }
    }
}