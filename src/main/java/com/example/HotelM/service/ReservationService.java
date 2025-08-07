package com.example.HotelM.service;

import com.example.HotelM.dto.CreateReservationDTO;
import com.example.HotelM.dto.ReservationResponseDTO;
import com.example.HotelM.entity.Reservation;
import com.example.HotelM.entity.Room;
import com.example.HotelM.repository.ReservationRepository;
import com.example.HotelM.repository.RoomRepository;
import com.example.HotelM.repository.CustomerRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {

    private final ReservationRepository repo;
    private final RoomRepository roomRepo;
    private final CustomerRepository custRepo;
    private final BookingService bookingService;
    private final MailService mailService;

    public ReservationService(ReservationRepository repo, RoomRepository roomRepo,
                              CustomerRepository custRepo, BookingService bookingService,
                              MailService mailService) {
        this.repo = repo;
        this.roomRepo = roomRepo;
        this.custRepo = custRepo;
        this.bookingService = bookingService;
        this.mailService = mailService;
    }

    @Transactional
    public ReservationResponseDTO create(CreateReservationDTO dto) {
        Room room = roomRepo.findById(dto.getRoomId()).orElseThrow(() -> new RuntimeException("Room not found"));
        if (!room.isAvailable()) throw new RuntimeException("Room is unavailable");

        Reservation r = new Reservation();
        r.setCustomer(custRepo.findById(dto.getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found")));
        r.setRoom(room);

        r.setReservedFromDate(dto.getReservedFromDate());
        r.setReservedFromTime(dto.getReservedFromTime());
        r.setReservedUntilDate(dto.getReservedUntilDate());
        r.setReservedUntilTime(dto.getReservedUntilTime());

        r.setCreatedAt(LocalDate.now());
        r.setStatus("PENDING");
        room.setAvailable(false);
        roomRepo.save(room);
        return map(repo.save(r));
    }

    @Transactional
    public ReservationResponseDTO confirm(int id) {
        Reservation r = repo.findById(id).orElseThrow(() -> new RuntimeException("Reservation not found"));
        if (!"PENDING".equalsIgnoreCase(r.getStatus())) throw new RuntimeException("Cannot confirm reservation");

        r.setStatus("CONFIRMED");
        repo.save(r);
        bookingService.createFromReservation(r);
        return map(r);
    }

    @Transactional
    public ReservationResponseDTO cancel(int id, boolean notify) {
        Reservation r = repo.findById(id).orElseThrow(() -> new RuntimeException("Reservation not found"));
        if ("CANCELLED".equalsIgnoreCase(r.getStatus())) throw new RuntimeException("Already cancelled");
        r.setStatus("CANCELLED");

        Room room = r.getRoom();
        room.setAvailable(true);
        roomRepo.save(room);

        repo.save(r);

        if (notify) {
            String email = r.getCustomer().getEmail();
            mailService.sendInvoice(email, "Reservation Cancelled", "Your reservation has been cancelled.");
        }
        return map(r);
    }

    public List<ReservationResponseDTO> list() {
        return repo.findAll().stream().map(this::map).collect(Collectors.toList());
    }

    @Scheduled(fixedRate = 30 * 60 * 1000)
    public void expirePending() {
        LocalDateTime cutoff = LocalDateTime.now().minusHours(3);
        repo.findByStatus("PENDING").stream()
                .filter(r -> {
                    LocalDateTime reservedUntil = LocalDateTime.of(r.getReservedUntilDate(), r.getReservedUntilTime());
                    return reservedUntil.isBefore(cutoff);
                })
                .forEach(r -> cancel(r.getId(), true));
    }


    private ReservationResponseDTO map(Reservation r) {
        ReservationResponseDTO dto = new ReservationResponseDTO();
        dto.setId(r.getId());
        dto.setCustomerId(r.getCustomer().getId());
        dto.setRoomId(r.getRoom().getId());
        dto.setReservedFromDate(r.getReservedFromDate());
        dto.setReservedFromTime(r.getReservedFromTime());
        dto.setReservedUntilDate(r.getReservedUntilDate());
        dto.setReservedUntilTime(r.getReservedUntilTime());
        dto.setStatus(r.getStatus());
        dto.setCreatedAt(r.getCreatedAt());

        dto.setCustomerFirstName(r.getCustomer().getFname());
        dto.setRoomNumber(r.getRoom().getRoomNumber());

        long days = java.time.temporal.ChronoUnit.DAYS.between(r.getReservedFromDate(), r.getReservedUntilDate());
        if (days <= 0) days = 1;
        dto.setTotalAmount(r.getRoom().getPrice() * days);

        return dto;
    }

    @Transactional
    public void deleteReservation(int id) {
        Reservation reservation = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        Room room = reservation.getRoom();
        if (!"CONFIRMED".equalsIgnoreCase(reservation.getStatus())) {
            room.setAvailable(true);
            roomRepo.save(room);
        }

        repo.deleteById(id);
    }



}
