package com.booking.hotel.repository;

import com.booking.hotel.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByGuestEmail(String guestEmail);
}
