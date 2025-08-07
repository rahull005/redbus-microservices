package com.redbus.BusService.controller;

import com.redbus.BusService.dtos.BusDto;
import com.redbus.BusService.dtos.BusRequest;
import com.redbus.BusService.dtos.BusResponse;
import com.redbus.BusService.service.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bus")
public class BusController {

    @Autowired
    BusService busService;

    @PostMapping("/addBus")
    public ResponseEntity<BusResponse> addBus(@RequestBody BusRequest bus){
        return ResponseEntity.ok(busService.addBus(bus));
    }

    @GetMapping("getAll")
    public ResponseEntity<List<BusResponse>> getAllBuses(){
        return ResponseEntity.ok(busService.getAllBuses());
    }

    @GetMapping("/search")
    public ResponseEntity<List<BusResponse>> search(@RequestParam String source,
                                                    @RequestParam String destination){
        return ResponseEntity.ok(busService.searchBuses(source,destination));
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<String> deleteBus(@PathVariable int id){
        busService.deleteBus(id);
        return ResponseEntity.ok("Bus deleted with id :"+id);
    }


    //for feign client
    @GetMapping("/getbusdetails/{busId}")
    public ResponseEntity<BusDto> getBusDetails(@PathVariable String busId) {
        return ResponseEntity.ok(busService.getBusById(busId));
    }
}
