package com.redbus.Booking_Service.dtos;

import lombok.Builder;

import java.util.List;
@Builder
public class BookingRequest {
    private String busId;
    private String userId;
    private List<Integer> seatNumbers;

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

    public List<Integer> getSeatNumbers() {
        return seatNumbers;
    }

    public void setSeatNumbers(List<Integer> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }
}
