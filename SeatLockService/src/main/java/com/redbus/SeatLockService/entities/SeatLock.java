package com.redbus.SeatLockService.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "redbus_seatlock")
@AllArgsConstructor
@NoArgsConstructor
public class SeatLock {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE,generator = "seq")
    @SequenceGenerator(name = "seq",sequenceName = "seq",allocationSize = 1)
    private int id;
    private String busId;
    private String userId;
    @ElementCollection
    @CollectionTable(name = "redbus_seat_numbers",
            joinColumns = @JoinColumn(name = "seat_lock_id"))
    @Column(name = "seat_number")
    private List<Integer> seatNumbers;
    private LocalDateTime lockTime;
    private int timeInSecs;
    private boolean isConfirmed;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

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

    public LocalDateTime getLockTime() {
        return lockTime;
    }

    public void setLockTime(LocalDateTime lockTime) {
        this.lockTime = lockTime;
    }

    public int getTimeInSecs() {
        return timeInSecs;
    }

    public void setTimeInSecs(int timeInSecs) {
        this.timeInSecs = timeInSecs;
    }

    public boolean isConfirmed() {
        return isConfirmed;
    }

    public void setConfirmed(boolean confirmed) {
        isConfirmed = confirmed;
    }
}
