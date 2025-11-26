package com.example.level_up_gamer_backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data 
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String category;
    private Integer price;
    private String imgSource;
    private Integer stock;
}
