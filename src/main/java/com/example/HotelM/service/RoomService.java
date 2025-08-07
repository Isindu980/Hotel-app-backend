package com.example.HotelM.service;

import com.example.HotelM.dto.RoomDTO;
import com.example.HotelM.entity.Room;
import com.example.HotelM.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {

    private final RoomRepository roomRepository;

    public RoomService(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    public Room createRoom(RoomDTO dto) {
        Room room = new Room();
        room.setRoomNumber(dto.getRoomNumber());
        room.setRoomType(dto.getRoomType());
        room.setBedType(dto.getBedType());
        room.setAvailable(dto.getAvailable() != null ? dto.getAvailable() : true);
        room.setPrice(dto.getPrice() != null ? dto.getPrice() : 0.0);
        room.setImagePath(dto.getImagePath());
        return roomRepository.save(room);
    }

    public Room updateRoom(int id, RoomDTO dto) {
        Optional<Room> optionalRoom = roomRepository.findById(id);
        if (optionalRoom.isEmpty()) return null;

        Room room = optionalRoom.get();

        if (dto.getRoomNumber() != null && !dto.getRoomNumber().isEmpty()) {
            room.setRoomNumber(dto.getRoomNumber());
        }
        if (dto.getRoomType() != null) room.setRoomType(dto.getRoomType());
        if (dto.getBedType() != null) room.setBedType(dto.getBedType());
        if (dto.getAvailable() != null) room.setAvailable(dto.getAvailable());
        if (dto.getPrice() != null) room.setPrice(dto.getPrice());
        if (dto.getImagePath() != null && !dto.getImagePath().isEmpty()) {
            room.setImagePath(dto.getImagePath());
        }

        return roomRepository.save(room);
    }

    public boolean deleteRoom(int id) {
        if (roomRepository.existsById(id)) {
            roomRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    public Room getRoomById(int id) {
        return roomRepository.findById(id).orElse(null);
    }

    public List<Room> getRoomsByAvailability(boolean available) {
        return roomRepository.findByAvailable(available);
    }

    public Optional<Room> getRoomByRoomNumber(String roomNumber) {
        return roomRepository.findByRoomNumber(roomNumber);
    }

}
