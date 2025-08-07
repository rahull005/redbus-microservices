package com.redbus.SeatLockService.repository;

import com.redbus.SeatLockService.SeatLockServiceApplication;
import com.redbus.SeatLockService.entities.SeatLock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SeatLockRepo extends JpaRepository<SeatLock,Integer> {
    List<SeatLock> findByBusId(String busId);
}
