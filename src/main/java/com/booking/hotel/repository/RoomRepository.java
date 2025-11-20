package com.booking.hotel.repository;

import com.booking.hotel.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface RoomRepository extends JpaRepository<Room, Long> {

    Room findByNumber(String number);

    @Query("""
           SELECT r FROM Room r
           WHERE r.active = true
             AND r.id NOT IN (
                 SELECT b.room.id FROM Booking b
                 WHERE b.status = 'CONFIRMED'
                   AND (:checkIn < b.checkOut AND :checkOut > b.checkIn)
             )
           """)
    List<Room> findAvailableRooms(@Param("checkIn") LocalDate checkIn,
                                  @Param("checkOut") LocalDate checkOut);
}
