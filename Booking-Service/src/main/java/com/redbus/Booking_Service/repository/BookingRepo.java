package com.redbus.Booking_Service.repository;

import com.redbus.Booking_Service.entities.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookingRepo extends JpaRepository<Booking,Integer> {
    Optional<Booking> findByBookingId(String bookingId);
}
