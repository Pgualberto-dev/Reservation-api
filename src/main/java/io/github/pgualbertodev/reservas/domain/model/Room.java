package io.github.pgualbertodev.reservas.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Objects;

@Setter
@Getter
@Entity
@Table(name = "room")//Cria uma tabela pelo JPA com o nome e tipo que eu coloquei como paramentro
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)// With the notation @GeneratedValue notation, MySQL generates the IDs automatically.
    private Integer id;
    private String name;
    private Integer capacity;


    public Room() {
    }

    public Room( String name, Integer capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Room room)) return false;
        return id != null && Objects.equals(id, room.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
