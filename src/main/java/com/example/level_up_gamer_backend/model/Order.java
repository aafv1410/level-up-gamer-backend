package com.example.level_up_gamer_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "ordenes")
@Data
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderNumber; 
    private String userEmail;
    private Double totalAmount;
    private String status; 
    
    private LocalDateTime date;

    
    @Column(columnDefinition = "TEXT")
    private String shippingDetails; 

    @Column(columnDefinition = "TEXT")
    private String cartItems; 
}