package com.tejobar.tejo_bar.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "cancha")
public class Cancha {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idCancha;

    private Boolean estado;
    private String disponibilidad;
}
