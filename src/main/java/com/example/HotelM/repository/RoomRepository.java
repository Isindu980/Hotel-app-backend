package com.example.HotelM.repository;

import com.example.HotelM.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoomRepository extends JpaRepository<Room, Integer> {
    List<Room> findByAvailable(boolean available);
    Optional<Room> findByRoomNumber(String roomNumber);

}

