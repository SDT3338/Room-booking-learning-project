package com.booking.bookings;


import java.time.LocalDateTime;


public class Booking {
    private long id;
    private long userId;
    private long roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BookingStatus status;


    public Booking(long id, long userId, long roomId, LocalDateTime startTime, LocalDateTime endTime, BookingStatus status) {
     this.id = id;
     this.userId = userId;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
        this.status = status;
    }


    public long getId() {
        return id;
    }


    public long getUserId() {
        return userId;
    }


    public long getRoomId() {
        return roomId;
    }


    public LocalDateTime getStartTime() {
        return startTime;
    }


    public LocalDateTime getEndTime() {
       return endTime;
     }


    public BookingStatus getStatus() {
        return status;
    }


    @Override
    public String toString() {
        return "Booking{" +
        "id=" + id + 
        ", userId=" + userId +
        ", roomId=" + roomId +
        ", startTime=" + startTime +
        ", endTime=" + endTime +
        ", status=" + status +
        "}";
    }
}