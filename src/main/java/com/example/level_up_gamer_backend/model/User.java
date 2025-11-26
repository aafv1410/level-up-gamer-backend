package com.example.level_up_gamer_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "usuarios")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    private String password; 
    private String nombre;
    private String apellidos;
    private String run;
    private String direccion;

    private String role; 

   
    private boolean active = true; 
}