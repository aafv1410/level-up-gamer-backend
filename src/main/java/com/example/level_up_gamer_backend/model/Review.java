package com.example.level_up_gamer_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "resenas")
@Data
public class Review {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;       
    private String productName; 
    private Integer rating;     
    
    @Column(columnDefinition = "TEXT")
    private String comment;     
    
    private LocalDateTime date; 
}