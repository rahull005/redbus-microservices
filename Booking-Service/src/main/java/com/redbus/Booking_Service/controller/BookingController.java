package com.redbus.Booking_Service.controller;

import com.redbus.Booking_Service.dtos.BookingRequest;
import com.redbus.Booking_Service.dtos.BookingResponse;
import com.redbus.Booking_Service.service.BookingService;
import jakarta.ws.rs.Path;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping("/book")
    public ResponseEntity<BookingResponse> createBooking(@RequestBody BookingRequest request) {
        return ResponseEntity.ok(bookingService.bookTicket(request));
    }

    @PostMapping("/{bookingId}/confirm")
    public ResponseEntity<BookingResponse> confirmBooking(@PathVariable String bookingId){
        BookingResponse bookingResponse = bookingService.confirmBooking(bookingId);
        return ResponseEntity.ok(bookingResponse);
    }
}
