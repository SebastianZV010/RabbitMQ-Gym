package co.com.gym.jpa.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Table(name = "miembros")
@Entity
@Data
public class MiembroEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    @Column(name = "name")
    private String nombre;
    @Column(name = "email")
    private String email;
    @Column(name = "fecha_inscripcion")
    private LocalDate fechaInscripcion;
}
