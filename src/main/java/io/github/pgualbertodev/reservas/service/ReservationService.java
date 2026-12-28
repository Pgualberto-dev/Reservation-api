package io.github.pgualbertodev.reservas.service;
import io.github.pgualbertodev.reservas.domain.model.Equipment;
import io.github.pgualbertodev.reservas.domain.model.Reservation;
import io.github.pgualbertodev.reservas.domain.model.ReservationStatus;
import io.github.pgualbertodev.reservas.domain.model.Room;
import io.github.pgualbertodev.reservas.repository.ReservationRepository;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final RoomService roomService;
    private final EquipmentService equipmentService;

    @Transactional
    public Reservation createReservation(Reservation reservation) {
        LocalDateTime now = LocalDateTime.now();
        if (reservation.getStartTime() == null||reservation.getEndTime() == null) {
            throw new IllegalArgumentException("Start and end time are required");
        }
        if (reservation.getStartTime().isBefore(now)){
            throw new IllegalArgumentException("tart time cannot be in the past");
        }
        if (!reservation.getEndTime().isAfter(reservation.getStartTime())){
            throw new IllegalArgumentException("End time must be after start time");
        }
        if (reservation.getRoom() == null) {
            throw new IllegalArgumentException("Room is required");
        }
        if (reservation.getEquipments() != null && !reservation.getEquipments().isEmpty()) {
            Set<Equipment> validEquipments = reservation.getEquipments().stream()
                    .map(eq -> equipmentService.findById(eq.getId()))
                    .collect(Collectors.toSet());
            reservation.setEquipments(validEquipments);
        }
        Room room = roomService.findById(reservation.getRoom().getId());
        if (reservation.getAttendeesCount() <= 0 || reservation.getAttendeesCount() > room.getCapacity()) {
            throw new IllegalArgumentException("Attendees cannot exceed room capacity");
        }
        boolean hasConflict = reservationRepository.existsConflictingReservation(
                room.getId(),
                reservation.getStartTime(),
                reservation.getEndTime(),
                ReservationStatus.CANCELLED
        );
        if (hasConflict) {
            throw new IllegalStateException("Room is already reserved for this time slot");
        }
        reservation.setRoom(room);
        reservation.setStatus(ReservationStatus.CONFIRMED);
        return reservationRepository.save(reservation);
    }

    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    public Reservation findById(Integer id) {
        return reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));
    }

    @Transactional
    public Reservation cancelReservation(Integer id) {
        Reservation reservation = findById(id);
        if (reservation.getStatus() == ReservationStatus.CANCELLED) {
            throw new IllegalStateException("Reservation is already cancelled");
        }
        reservation.setStatus(ReservationStatus.CANCELLED);
        return reservation;
    }
}
