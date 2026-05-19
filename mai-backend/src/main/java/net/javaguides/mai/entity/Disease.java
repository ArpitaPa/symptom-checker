package net.javaguides.mai.entity;

import lombok.Data;
import jakarta.persistence.*;

@Entity
@Data
public class Disease {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String symptoms;

    public String getName() {
        return name;
    }
}
