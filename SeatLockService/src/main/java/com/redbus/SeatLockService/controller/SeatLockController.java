package com.redbus.SeatLockService.controller;

import com.redbus.SeatLockService.service.SeatLockService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class SeatLockController {
    @Autowired
    SeatLockService seatLockService;

    @PostMapping("/lock")
    public String lockSeat(@RequestParam String busId,
                           @RequestParam String userId,
                           @RequestParam List<Integer> seats,
                           @RequestParam(defaultValue = "60") int timeOutSecs){
        log.info("In Controller : Fetching the bus through the given details like bus Id, userId and List of seats");
        return seatLockService.lockSeats(busId,userId,seats,timeOutSecs);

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
