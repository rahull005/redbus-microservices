package com.redbus.Booking_Service.dtos;

import lombok.Builder;

import java.util.List;
@Builder
public class BookingRequest {
    private String busId;
    private String userId;
    private List<Integer> seats;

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
}
