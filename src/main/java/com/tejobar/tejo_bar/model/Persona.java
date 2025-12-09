package com.tejobar.tejo_bar.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "persona")
@Inheritance(strategy = InheritanceType.JOINED)
public class Persona {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPersona")
    private Integer idPersona;

    @Column(name = "nombre")
    private String nombre;
    
    @Column(name = "correo", unique = true)
    private String correo;
    
    @Column(name = "contrasena")
    private String contrasena;
    
    @Column(name = "numero")
    private String numero;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "rol")
    private Rol rol;

    public enum Rol {
        jugador, capitan, admin
    }
}
