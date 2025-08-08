package com.redbus.SeatLockService.controller;

import com.redbus.SeatLockService.dtos.SeatLockRequest;
import com.redbus.SeatLockService.service.SeatLockService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequestMapping("/seatLock")
public class SeatLockController {
    @Autowired
    SeatLockService seatLockService;

    @PostMapping("/lock")
    public String lockSeats(@RequestBody SeatLockRequest request) {
        return seatLockService.lockSeats(
                request.getBusId(),
                request.getUserId(),
                request.getSeats(),
                request.getTimeOutSecs()
        );
    }

    @PostMapping("/confirm-seats")
    public String confirmBooking(@RequestParam String busId,@RequestParam String userId){
        return seatLockService.confirmBooking(busId,userId);
    }

    @GetMapping("/getLockedSeats")
    public List<Integer> getLockedSeats(@PathVariable String busId){
        return seatLockService.getAllLockedSeats(busId);
    }
}
