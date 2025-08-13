package com.redbus.Booking_Service.service;

import com.redbus.Booking_Service.dtos.BookingRequest;
import com.redbus.Booking_Service.dtos.BookingResponse;
import com.redbus.Booking_Service.dtos.BusDto;
import com.redbus.Booking_Service.dtos.SeatLockRequest;
import com.redbus.Booking_Service.entities.Booking;
import com.redbus.Booking_Service.repository.BookingRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingService {
    //we used @RequiredArgsConstructor..helps in creating the constructor automatically when required
    private final WebClient.Builder webclient;
    private final BookingRepo bookingRepo;

    public BookingResponse bookTicket(BookingRequest bookingRequest){
        //lock seats
        SeatLockRequest lockRequest = new SeatLockRequest(
                bookingRequest.getBusId(),
                bookingRequest.getUserId(),
                bookingRequest.getSeats(),
                60 // timeout in seconds
        );
        String seatLockResponse = webclient.baseUrl("http://SEATLOCKSERVICE")
                .build()
                .post()
                .uri("/seatLock/lock")
                .bodyValue(lockRequest)
                .retrieve()
                .bodyToMono(String.class)
                .block();
//        String seatLockResponse = webclient.build()
//                .post()
//                .uri("http://SEATLOCKSERVICE/seatLock/lock")
//                .bodyValue(lockRequest)
//                .retrieve()
//                .bodyToMono(String.class)
//                .block();


        if (!"SEATS_LOCKED_SUCCESSFULLY".equalsIgnoreCase(seatLockResponse)) {
            throw new RuntimeException("SEAT_LOCKING_FAILED: " + seatLockResponse);
        }

        BusDto bus = webclient
                .baseUrl("http://BUSSERVICE")
                .build()
                .get()
                .uri("/bus/getbusdetails/" + bookingRequest.getBusId())
                .retrieve()
                .bodyToMono(BusDto.class)
                .block();

        double totalAmount = bus.getFare() * bookingRequest.getSeats().size();

//        Booking booking = Booking.builder()
//                .bookingId(UUID.randomUUID().toString())
//                .userId(bookingRequest.getUserId())
//                .busId(bookingRequest.getBusId())
//                .seatNumbers(bookingRequest.getSeatNumbers())
//                .totalAmount(totalAmount)
//                .bookingTime(LocalDateTime.now())
//                .confirmed(true) // assuming auto-confirm
//                .build();
//
//        Booking saved = bookingRepo.save(booking);
//
//        // 4. Build Response
//        return BookingResponse.builder()
//                .bookingId(saved.getBookingId())
//                .userId(saved.getUserId())
//                .busId(saved.getBusId())
//                .seatNumbers(saved.getSeatNumbers())
//                .totalAmount(saved.getTotalAmount())
//                .confirmed(saved.isConfirmed())
//                .build();
//    }
        // Step 3: Save booking locally
        Booking booking = new Booking();
        booking.setBookingId(UUID.randomUUID().toString());
        booking.setUserId(bookingRequest.getUserId());
        booking.setBusId(bookingRequest.getBusId());
        booking.setSeatNumbers(bookingRequest.getSeats());
        booking.setTotalAmount(totalAmount);
        booking.setBookingTime(LocalDateTime.now());
        booking.setConfirmed(false);

        Booking saved = bookingRepo.save(booking);

        return new BookingResponse(
                saved.getBookingId(),
                saved.getUserId(),
                saved.getBusId(),
                saved.getSeatNumbers(),
                saved.isConfirmed(),
                saved.getTotalAmount(),
                saved.getBookingTime()
        );
    }

    public BookingResponse confirmBooking(String bookingId) {
        Booking booking = bookingRepo.findByBookingId(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));
        log.info(booking.getBusId());

        Boolean confirmed = webclient.build()
                .post()
                .uri(uriBuilder -> uriBuilder
                        .scheme("http")
                        .host("SEATLOCKSERVICE")
                        .path("/seatLock/confirm")
                        .queryParam("busId", booking.getBusId())
                        .queryParam("userId", booking.getUserId())
                        .queryParam("seats", String.join(",", booking.getSeatNumbers().stream().map(String::valueOf).toList()))
                        .build())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();
//        Boolean confirmed = webclient.build()
//                .post()
//                .uri(uriBuilder -> uriBuilder
//                        .scheme("http")
//                        .host("SEATLOCKSERVICE")
//                        .path("/seatLock/confirm")
//                        .queryParam("busId", booking.getBusId())
//                        .queryParam("userId", booking.getUserId())
//                        .build())
//                .retrieve()
//                .bodyToMono(Boolean.class)
//                .block();

        if (Boolean.FALSE.equals(confirmed)) {
            throw new RuntimeException("Seat confirmation failed.");
        }

        booking.setConfirmed(true);
        Booking updated = bookingRepo.save(booking);

        return new BookingResponse(
                updated.getBookingId(),
                updated.getUserId(),
                updated.getBusId(),
                updated.getSeatNumbers(),
                updated.isConfirmed(),
                updated.getTotalAmount(),
                updated.getBookingTime()
        );
    }

    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    public BookingResponse getBookingById(String bookingId) {
        Booking booking = bookingRepo.findByBookingId(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found with ID: " + bookingId));

        return new BookingResponse(
                booking.getBookingId(),
                booking.getUserId(),
                booking.getBusId(),
                booking.getSeatNumbers(),
                booking.isConfirmed(),
                booking.getTotalAmount(),
                booking.getBookingTime()
        );
    }
}





/*
    here in the service we have two things that are:
    1.bodyValue:
          here we use body value in the webclient builder to post the requestbody to the user
          that means we are sending the request body to the another microservice:
                .post()
                .uri("http://SEATLOCK-SERVICE/seatlock/lock")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();




    2.if you are sending in the requestparam...we have to use the
           UriComponentsBuilder uriBuilder = UriComponentsBuilder
            .fromUriString("http://SEATLOCK-SERVICE/seatLock/lock")
            .queryParam("busId", request.getBusId())
            .queryParam("userId", request.getUserId())
            .queryParam("seats", String.join(",", request.getSeatNumbers().stream()
                             .map(String::valueOf).toList()))
            .queryParam("timeOutSecs", 60);

String result = webClientBuilder.build()
        .post()
        .uri(uriBuilder.toUriString())
        .retrieve()
        .bodyToMono(String.class)
        .block();

 */
