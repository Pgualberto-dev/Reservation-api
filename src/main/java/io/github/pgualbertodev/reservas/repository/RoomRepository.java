package io.github.pgualbertodev.reservas.repository;

import io.github.pgualbertodev.reservas.domain.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoomRepository extends JpaRepository<Room, Integer> {
}
