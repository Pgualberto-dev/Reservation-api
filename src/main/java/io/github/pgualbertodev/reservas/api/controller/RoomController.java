package io.github.pgualbertodev.reservas.api.controller;


import io.github.pgualbertodev.reservas.domain.model.Room;
import io.github.pgualbertodev.reservas.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/rooms")
@RequiredArgsConstructor
public class RoomController {

    private final RoomService roomService;

    @PostMapping
    public ResponseEntity <Room> createRoom(@RequestBody Room room) {
        Room created= roomService.createRoom(room);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
    @GetMapping
    public List<Room> getAllRooms() {
        return roomService.findAll();
    }
    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Integer id) {
        return roomService.findById(id);
    }

}
