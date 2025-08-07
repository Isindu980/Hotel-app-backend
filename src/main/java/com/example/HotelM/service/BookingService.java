package com.example.HotelM.service;

import com.example.HotelM.dto.BookingDTO;
import com.example.HotelM.dto.BookingResponseDTO;
import com.example.HotelM.dto.BookingResponseDTO.CustomerInfo;
import com.example.HotelM.dto.BookingResponseDTO.RoomInfo;
import com.example.HotelM.dto.BookingResponseDTO.RoomboyInfo;
import com.example.HotelM.entity.*;
import com.example.HotelM.repository.BookingRepository;
import com.example.HotelM.repository.CustomerRepository;
import com.example.HotelM.repository.EmployeeRepository;
import com.example.HotelM.repository.RoomRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.Month;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CustomerRepository customerRepository;
    private final RoomRepository roomRepository;
    private final EmployeeRepository employeeRepository;

    public BookingService(BookingRepository bookingRepository,
                          CustomerRepository customerRepository,
                          RoomRepository roomRepository,
                          EmployeeRepository employeeRepository) {
        this.bookingRepository = bookingRepository;
        this.customerRepository = customerRepository;
        this.roomRepository = roomRepository;
        this.employeeRepository = employeeRepository;
    }

    public BookingResponseDTO createBooking(BookingDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Room room = roomRepository.findById(dto.getRoomId())
                .orElseThrow(() -> new RuntimeException("Room not found"));
        Employee roomboy = employeeRepository.findById(dto.getRoomboyId())
                .filter(emp -> "ROOMBOY".equalsIgnoreCase(emp.getRole()))
                .orElseThrow(() -> new RuntimeException("Invalid Roomboy"));

        if (!room.isAvailable()) {
            throw new RuntimeException("Room is not available");
        }

        long days = ChronoUnit.DAYS.between(dto.getCheckInDate(), dto.getCheckOutDate());
        if (days <= 0) {
            throw new RuntimeException("Invalid date range for booking");
        }

        Booking booking = new Booking();
        booking.setCustomer(customer);
        booking.setRoom(room);
        booking.setRoomboy(roomboy);
        booking.setCheckInDate(dto.getCheckInDate());
        booking.setCheckInTime(dto.getCheckInTime());
        booking.setCheckOutDate(dto.getCheckOutDate());
        booking.setCheckOutTime(dto.getCheckInTime());
        booking.setSpecialRequest(dto.getSpecialRequest());
        booking.setTotalAmount(room.getPrice() * days);
        booking.setStatus("Booked");

        room.setAvailable(false);
        roomRepository.save(room);

        Booking savedBooking = bookingRepository.save(booking);
        return mapToResponseDTO(savedBooking);
    }

    public BookingResponseDTO updateBookingStatus(int id, String newStatus) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus(newStatus.toUpperCase());

        if ("CANCELLED".equalsIgnoreCase(newStatus) || "COMPLETED".equalsIgnoreCase(newStatus)) {
            Room room = booking.getRoom();
            room.setAvailable(true);
            roomRepository.save(room);
        }

        Booking updated = bookingRepository.save(booking);
        return mapToResponseDTO(updated);
    }

    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public BookingResponseDTO getBookingById(int id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return mapToResponseDTO(booking);
    }

    public List<BookingResponseDTO> getBookingsByCustomerId(int customerId) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        return bookingRepository.findByCustomer(customer)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    public void deleteBooking(int id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if ("CANCELLED".equalsIgnoreCase(booking.getStatus()) || "COMPLETED".equalsIgnoreCase(booking.getStatus())) {
            Room room = booking.getRoom();
            room.setAvailable(true);
            roomRepository.save(room);
        }

        bookingRepository.deleteById(id);
    }

    private BookingResponseDTO mapToResponseDTO(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();
        dto.setId(booking.getId());
        dto.setCheckInDate(booking.getCheckInDate());
        dto.setCheckInTime(booking.getCheckInTime());
        dto.setCheckOutDate(booking.getCheckOutDate());
        dto.setCheckOutTime(booking.getCheckOutTime());
        dto.setSpecialRequest(booking.getSpecialRequest());
        dto.setTotalAmount(booking.getTotalAmount());
        dto.setStatus(booking.getStatus());

        Customer customer = booking.getCustomer();
        dto.setCustomer(new CustomerInfo(customer.getId(), customer.getFname(), customer.getEmail(), customer.getPhone()));

        Room room = booking.getRoom();
        dto.setRoom(new RoomInfo(room.getId(), room.getRoomNumber(), room.getPrice()));

        Employee roomboy = booking.getRoomboy();
        dto.setRoomboy(new RoomboyInfo(roomboy.getId(), roomboy.getUsername()));

        return dto;
    }

    public BookingResponseDTO createFromReservation(Reservation r) {
        Booking booking = new Booking();
        booking.setCustomer(r.getCustomer());
        booking.setRoom(r.getRoom());
        booking.setCheckInDate(r.getReservedFromDate());
        booking.setCheckInTime(r.getReservedFromTime());
        booking.setCheckOutDate(r.getReservedUntilDate());
        booking.setCheckOutTime(r.getReservedUntilTime());
        booking.setSpecialRequest("From reservation");
        booking.setTotalAmount(r.getRoom().getPrice());
        booking.setStatus("BOOKED");

        // Assign a Roomboy (pick any available one or random for now)
        Employee roomboy = employeeRepository.findAll().stream()
                .filter(e -> "ROOMBOY".equalsIgnoreCase(e.getRole()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No Roomboy available"));

        booking.setRoomboy(roomboy);
        r.getRoom().setAvailable(false);
        roomRepository.save(r.getRoom());

        Booking saved = bookingRepository.save(booking);
        return mapToResponseDTO(saved);
    }

    public Map<Integer, Long> getMonthlyBookingCount() {
        List<Booking> bookings = bookingRepository.findAll();

        Map<Integer, Long> monthlyCount = new HashMap<>();

        bookings.forEach(b -> {
            int month = b.getCheckInDate().getMonthValue(); // 1 = January, 12 = December
            monthlyCount.put(month, monthlyCount.getOrDefault(month, 0L) + 1);
        });

        return monthlyCount;
    }


}
