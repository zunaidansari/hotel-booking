package com.booking.hotel.service;

import com.booking.hotel.dto.BookingRequest;
import com.booking.hotel.dto.BookingResponse;
import com.booking.hotel.entity.Booking;
import com.booking.hotel.entity.Room;
import com.booking.hotel.repository.BookingRepository;
import com.booking.hotel.repository.RoomRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;

    public BookingService(BookingRepository bookingRepository, RoomRepository roomRepository) {
        this.bookingRepository = bookingRepository;
        this.roomRepository = roomRepository;
    }

    public BookingResponse bookRoom(BookingRequest req) {

        if (req.getCheckIn() == null || req.getCheckOut() == null) {
            throw new IllegalArgumentException("Check-in and Check-out dates are required");
        }

        if (!req.getCheckOut().isAfter(req.getCheckIn())) {
            throw new IllegalArgumentException("Check-out date must be after Check-in date");
        }

        Room room;

        // If user picks a specific room
        if (req.getRoomId() != null) {
            room = roomRepository.findById(req.getRoomId())
                    .orElseThrow(() -> new IllegalArgumentException("Room not found"));

            boolean available = roomRepository.findAvailableRooms(req.getCheckIn(), req.getCheckOut())
                    .stream()
                    .anyMatch(r -> r.getId().equals(room.getId()));

            if (!available) {
                throw new IllegalArgumentException("Room not available in selected date range");
            }

        } else {
            // Auto-assign first available room
            room = roomRepository.findAvailableRooms(req.getCheckIn(), req.getCheckOut())
                    .stream()
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("No rooms available"));
        }

        Booking booking = Booking.builder()
                .room(room)
                .guestName(req.getGuestName())
                .guestEmail(req.getGuestEmail())
                .checkIn(req.getCheckIn())
                .checkOut(req.getCheckOut())
                .status(Booking.BookingStatus.CONFIRMED)
                .build();

        Booking saved = bookingRepository.save(booking);

        return BookingResponse.builder()
                .bookingId(saved.getId())
                .roomId(room.getId())
                .roomNumber(room.getNumber())
                .guestName(saved.getGuestName())
                .guestEmail(saved.getGuestEmail())
                .checkIn(saved.getCheckIn())
                .checkOut(saved.getCheckOut())
                .status(saved.getStatus())
                .build();
    }

    public BookingResponse cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found"));

        if (booking.getStatus() == Booking.BookingStatus.CANCELLED) {
            throw new IllegalArgumentException("Booking is already cancelled");
        }

        booking.setStatus(Booking.BookingStatus.CANCELLED);
        Booking saved = bookingRepository.save(booking);

        return BookingResponse.builder()
                .bookingId(saved.getId())
                .roomId(saved.getRoom().getId())
                .roomNumber(saved.getRoom().getNumber())
                .guestName(saved.getGuestName())
                .guestEmail(saved.getGuestEmail())
                .checkIn(saved.getCheckIn())
                .checkOut(saved.getCheckOut())
                .status(saved.getStatus())
                .build();
    }

    public Optional<Booking> getBooking(Long id) {
        return bookingRepository.findById(id);
    }
}
