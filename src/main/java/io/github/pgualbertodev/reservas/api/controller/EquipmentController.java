package io.github.pgualbertodev.reservas.api.controller;


import io.github.pgualbertodev.reservas.domain.model.Equipment;
import io.github.pgualbertodev.reservas.service.EquipmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/equipments")
@RequiredArgsConstructor
public class EquipmentController {

    private final EquipmentService equipmentService;

    @PostMapping
    public ResponseEntity <Equipment> createEquipment(@RequestBody Equipment equipment) {
        Equipment createdEquipment = equipmentService.createEquipment(equipment);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdEquipment);
    }

    @GetMapping
    public List<Equipment> getAllEquipments() {
        return equipmentService.findAll();
    }

    @GetMapping("/{id}")
    public Equipment getEquipmentById(@PathVariable Integer id) {
        return equipmentService.findById(id);
    }
}
