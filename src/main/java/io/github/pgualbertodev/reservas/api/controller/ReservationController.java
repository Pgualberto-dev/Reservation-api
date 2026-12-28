package io.github.pgualbertodev.reservas.api.controller;

import io.github.pgualbertodev.reservas.domain.model.Reservation;
import io.github.pgualbertodev.reservas.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    @PostMapping
    public ResponseEntity <Reservation> createReservation(@RequestBody Reservation reservation) {
        Reservation reservationCreated = reservationService.createReservation(reservation);
        return ResponseEntity.status(HttpStatus.CREATED).body(reservationCreated);
    }

    @GetMapping
    public List<Reservation> getAllReservations() {
        return reservationService.findAll();
    }
    @GetMapping("/{id}")
    public Reservation getReservationById(@PathVariable Integer id) {
        return reservationService.findById(id);
    }
    @PatchMapping("/{id}/cancel")
    public ResponseEntity <Reservation> cancelReservation(@PathVariable Integer id) {
        return  ResponseEntity.status(HttpStatus.OK).body(reservationService.cancelReservation(id));
    }
}
