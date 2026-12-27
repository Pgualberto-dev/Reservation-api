package io.github.pgualbertodev.reservas.repository;

import io.github.pgualbertodev.reservas.domain.model.Equipment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipmentRepository extends JpaRepository<Equipment, Integer> {
}
