package com.example.HotelM.controller;

import com.example.HotelM.dto.CreateReservationDTO;
import com.example.HotelM.dto.ReservationResponseDTO;
import com.example.HotelM.service.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService svc;

    public ReservationController(ReservationService svc) {
        this.svc = svc;
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @PostMapping
    public ResponseEntity<ReservationResponseDTO> create(@RequestBody CreateReservationDTO dto) {
        return ResponseEntity.ok(svc.create(dto));
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @PatchMapping("/{id}/confirm")
    public ResponseEntity<ReservationResponseDTO> confirm(@PathVariable int id) {
        return ResponseEntity.ok(svc.confirm(id));
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @PatchMapping("/{id}/cancel")
    public ResponseEntity<ReservationResponseDTO> cancel(@PathVariable int id) {
        return ResponseEntity.ok(svc.cancel(id, true));
    }

    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @GetMapping
    public ResponseEntity<List<ReservationResponseDTO>> list() {
        return ResponseEntity.ok(svc.list());
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteReservation(@PathVariable int id) {
        svc.deleteReservation(id);
        return ResponseEntity.noContent().build();
    }

}
