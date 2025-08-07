package com.redbus.BusService.repository;

import com.redbus.BusService.entities.Bus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BusRepository extends JpaRepository<Bus,Integer> {
    List<Bus> findBySourceIgnoreCaseAndDestinationIgnoreCase(String source,String destination);
    Optional<Bus> findByBusId(String busId);
}
