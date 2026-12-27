package io.github.pgualbertodev.reservas.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Getter @Setter
@Entity
@Table(name = "reservation")
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private Integer attendeesCount;
    @Enumerated(EnumType.STRING)
    private ReservationStatus status;
    private String requesterName;
    @ManyToOne
    @JoinColumn(name = "room_id")
    private Room room;
    @ManyToMany
    @JoinTable(
            name = "reservation_equipment",
            joinColumns = @JoinColumn(name = "reservation_id"),
            inverseJoinColumns = @JoinColumn(name = "equipment_id")
    )
    private Set<Equipment> equipments = new HashSet<>();

    public Reservation() {
    }

    public Reservation(LocalDateTime startTime, LocalDateTime endTime, Integer attendeesCount, ReservationStatus status, String requesterName, Room room, Set<Equipment> equipments) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.attendeesCount = attendeesCount;
        this.status = status;
        this.requesterName = requesterName;
        this.room = room;
        this.equipments = equipments;
    }

    @Override
    public final boolean equals(Object a) {
        if (this == a) return true;
        if (!(a instanceof Reservation reservation)) return false;
        return id != null && Objects.equals(id, reservation.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
