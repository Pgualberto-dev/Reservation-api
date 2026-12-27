package io.github.pgualbertodev.reservas.service;

import io.github.pgualbertodev.reservas.domain.model.Equipment;
import io.github.pgualbertodev.reservas.repository.EquipmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipmentService {

    private final EquipmentRepository equipmentRepository;
    public Equipment createEquipment(Equipment equipment) {
        return equipmentRepository.save(equipment);
    }

    public Equipment findById(Integer id) {
        return equipmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Equipment not found"));
    }

    public List<Equipment> findAll() {
        return equipmentRepository.findAll();
    }
}
