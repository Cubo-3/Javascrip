package com.tejobar.tejo_bar.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "producto")
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProducto;

    private String nombre;
    private Double precio;
    private Integer stock;
    private LocalDate fechaVencimiento;
    private String urlImg;
}
