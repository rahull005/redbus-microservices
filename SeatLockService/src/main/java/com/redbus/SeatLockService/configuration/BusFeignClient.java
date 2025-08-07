package com.redbus.SeatLockService.configuration;

import com.redbus.SeatLockService.dtos.BusDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="busservice",path = "/bus")
public interface BusFeignClient {
    @GetMapping("/getbusdetails/{busId}")
    BusDto getBusDetails(@PathVariable String busId);
}
