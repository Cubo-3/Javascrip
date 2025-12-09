package com.tejobar.tejo_bar.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "partido")
public class Partido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idPartido;

    private LocalDate fecha;
    private String hora;
    private String capitan;
    private Integer cancha; // FK to Cancha

    @Enumerated(EnumType.STRING)
    private EstadoPartido estado;

    public enum EstadoPartido {
        Pendiente, Confirmada, Cancelada
    }
}
