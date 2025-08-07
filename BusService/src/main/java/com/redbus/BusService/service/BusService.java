package com.redbus.BusService.service;
import com.redbus.BusService.dtos.BusDto;
import com.redbus.BusService.dtos.BusRequest;
import com.redbus.BusService.dtos.BusResponse;
import com.redbus.BusService.entities.Bus;
import com.redbus.BusService.repository.BusRepository;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class BusService {

    @Autowired
    BusRepository busRepository;

    @Autowired
    ModelMapper modelMapper;

    public BusResponse addBus(BusRequest request){
        Bus bus = Bus.builder()
                .busId(request.getBusId())
                .busName(request.getBusName())
                .busType(request.getBusType())
                .source(request.getSource())
                .destination(request.getDestination())
                .totalSeats(request.getTotalSeats())
                .fare(request.getFare())
                .departureTime(request.getDepartureTime())
                .arrivalTime(request.getArrivalTime())
                .build();
        return mapToDto(busRepository.save(bus));
    }

    private BusResponse mapToDto(Bus bus) {
        BusResponse response = new BusResponse();
        response.setBusId(bus.getBusId());
        response.setId(bus.getId());
        response.setBusName(bus.getBusName());
        response.setBusType(bus.getBusType());
        response.setSource(bus.getSource());
        response.setDestination(bus.getDestination());
        response.setTotalSeats(bus.getTotalSeats());
        response.setFare(bus.getFare());
        response.setDepartureTime(bus.getDepartureTime());
        response.setArrivalTime(bus.getArrivalTime());
        return response;
    }

    public List<BusResponse> getAllBuses(){
        return busRepository.findAll().stream()
                .map(bus -> mapToDto(bus))
                .collect(Collectors.toList());
    }

    public void deleteBus(int id){
        busRepository.deleteById(id);
        log.info("Bus deleted with id :{}",id);
    }

    public List<BusResponse> searchBuses(String source,String destination){
        return (List<BusResponse>) busRepository.findBySourceIgnoreCaseAndDestinationIgnoreCase(source,destination)
                .stream()
                .map(bus->mapToDto(bus))
                .collect(Collectors.toList());
    }

    public BusDto getBusById(String busId) {
        Bus bus = busRepository.findByBusId(busId)
                .orElseThrow(() -> new RuntimeException("Bus not found with the given Id :"+busId));
        BusDto busDto = modelMapper.map(bus, BusDto.class);
        return busDto;
    }
}
