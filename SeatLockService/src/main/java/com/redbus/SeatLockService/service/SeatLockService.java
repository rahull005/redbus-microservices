package com.redbus.SeatLockService.service;

import com.redbus.SeatLockService.configuration.BusFeignClient;
import com.redbus.SeatLockService.dtos.BusDto;
import com.redbus.SeatLockService.entities.SeatLock;
import com.redbus.SeatLockService.repository.SeatLockRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
public class SeatLockService {
    @Autowired
    SeatLockRepo seatLockRepo;

    @Autowired
    BusFeignClient busFeignClient;

    public synchronized String lockSeats(String busId, String userId, List<Integer> seats,int timeoutsecs){
        log.info("Entered into seatlock service from controller by bus details");
        BusDto bus = busFeignClient.getBusDetails(busId);
        int totalSeats  = bus.getTotalSeats();

        log.info("fetched details from bus-service by open-feign, the total no of seats are : "+totalSeats);

        for (int seat : seats) {
            if (seat < 1 || seat > totalSeats) {
                throw new RuntimeException("Seat number " + seat + " is invalid for this bus.");
            }
        }

        Set<Integer> lockedseats = seatLockRepo.findByBusId(busId)
                .stream()
                .filter(seat -> !seat.isConfirmed() && !isExpired(seat))
                .flatMap(lock->lock.getSeatNumbers().stream())
                .collect(Collectors.toSet());

        for(int seat : seats){
            if(lockedseats.contains(seat)){
                throw new RuntimeException("Seat with number :"+seat+" is already locked");
            }
        }

        SeatLock lock = new SeatLock();
        lock.setBusId(busId);
        lock.setUserId(userId);
        lock.setSeatNumbers(seats);
        lock.setLockTime(LocalDateTime.now());
        lock.setTimeInSecs(timeoutsecs);
        lock.setConfirmed(false);

        seatLockRepo.save(lock);
        return "Seats locked successfully.";
    }

    public synchronized String confirmBooking(String busId,String userId){
        List<SeatLock> locks = seatLockRepo.findByBusId(busId);
        boolean anyLocked = false;

        for(SeatLock lock : locks){
            if(!lock.isConfirmed() && lock.getUserId().equals(userId) && !isExpired(lock)){
                lock.setConfirmed(true);
                seatLockRepo.save(lock);
                anyLocked = true;
            }
        }
        if(!anyLocked) throw new RuntimeException("No active locks found");
        return "Seats Booked successfully";
    }

    public boolean isExpired(SeatLock seat){
        return seat.getLockTime().plusSeconds(seat.getTimeInSecs()).isBefore(LocalDateTime.now());
    }

    public List<Integer> getAllLockedSeats(String busId){
        return seatLockRepo.findByBusId(busId)
                .stream()
                .filter(lock->!lock.isConfirmed() && !isExpired(lock))
                .flatMap(lock -> lock.getSeatNumbers().stream())
                .collect(Collectors.toList());
    }

    @Scheduled(fixedRate = 50000)
    public void CleanUpExpiredSeats(){
        List<SeatLock> allSeats = seatLockRepo.findAll();
        for(SeatLock lock : allSeats){
            if(!lock.isConfirmed() && isExpired(lock)){
                seatLockRepo.delete(lock);
            }
        }
    }
}
