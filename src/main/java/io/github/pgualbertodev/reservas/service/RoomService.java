package io.github.pgualbertodev.reservas.service;

import io.github.pgualbertodev.reservas.domain.model.Room;
import io.github.pgualbertodev.reservas.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RoomService {

    private final RoomRepository roomRepository;
    public Room createRoom(Room room) {
        return roomRepository.save(room);
    }

    public Room findById(Integer id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room not found"));
    }

    public List<Room> findAll() {
        return roomRepository.findAll();
    }
}
