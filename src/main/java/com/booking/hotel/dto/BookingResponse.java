package com.booking.hotel.dto;

import com.booking.hotel.entity.Booking;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookingResponse {

    private Long bookingId;
    private Long roomId;
    private String roomNumber;
    private String guestName;
    private String guestEmail;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private Booking.BookingStatus status;
}
