package io.github.pgualbertodev.reservas.domain.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.util.Objects;

@Setter
@Getter
@Entity
@Table(name = "equipment")
public class Equipment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Integer quantity;

    public Equipment() {
    }

    public Equipment(String name, Integer quantity) {
        this.name = name;
        this.quantity = quantity;
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Equipment equipment)) return false;
        return id != null && id.equals(equipment.id);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
