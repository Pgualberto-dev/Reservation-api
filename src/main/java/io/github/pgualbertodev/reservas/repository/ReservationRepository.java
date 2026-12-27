package io.github.pgualbertodev.reservas.repository;

import io.github.pgualbertodev.reservas.domain.model.Reservation;
import io.github.pgualbertodev.reservas.domain.model.ReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;

public interface ReservationRepository extends JpaRepository<Reservation, Integer> {

    @Query("""
    SELECT COUNT(r) > 0
    FROM Reservation r
    WHERE r.room.id = :roomId
      AND r.status <> :cancelledStatus
      AND r.startTime < :endTime
      AND r.endTime > :startTime
""")
    boolean existsConflictingReservation(
            @Param("roomId") Integer roomId,
            @Param("startTime") LocalDateTime startTime,
            @Param("endTime") LocalDateTime endTime,
            @Param("cancelledStatus") ReservationStatus cancelledStatus
    );
}
