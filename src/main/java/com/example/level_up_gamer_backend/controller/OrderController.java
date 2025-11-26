package com.example.level_up_gamer_backend.controller;

import com.example.level_up_gamer_backend.model.Order;
import com.example.level_up_gamer_backend.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication; 
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:5173")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/orders")
    public Order crearOrden(@RequestBody Map<String, Object> orderData) {
        return orderService.createOrder(orderData);
    }

    @GetMapping("/admin/orders")
    public List<Order> listarOrdenes() {
        return orderService.getAllOrders();
    }

  
    @GetMapping("/my-orders")
    public List<Order> misOrdenes(Authentication authentication) {
        String email = authentication.getName(); 
        return orderService.getOrdersByUser(email);
    }

    @PatchMapping("/admin/orders/{id}/status")
    public Order cambiarEstado(@PathVariable Long id, @RequestBody Map<String, String> body) {
        return orderService.updateStatus(id, body.get("status"));
    }
}