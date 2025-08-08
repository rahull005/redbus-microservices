package com.redbus.Booking_Service.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class SeatLockRequest {
    private String busId;
    private String userId;
    private List<Integer> seats;
    private int timeOutSecs = 60;

    public String getBusId() {
        return busId;
    }

    public void setBusId(String busId) {
        this.busId = busId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public List<Integer> getSeats() {
        return seats;
    }

    public void setSeats(List<Integer> seats) {
        this.seats = seats;
    }

    public int getTimeOutSecs() {
        return timeOutSecs;
    }

    public void setTimeOutSecs(int timeOutSecs) {
        this.timeOutSecs = timeOutSecs;
    }
}

