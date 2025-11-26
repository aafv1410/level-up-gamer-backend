package com.example.level_up_gamer_backend.service;

import com.example.level_up_gamer_backend.model.Order;
import com.example.level_up_gamer_backend.repository.OrderRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductService productService;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Transactional
    public Order createOrder(Map<String, Object> orderData) {
        
        try {
            List<Map<String, Object>> items = (List<Map<String, Object>>) orderData.get("cartItems");
            for (Map<String, Object> item : items) {
                Long prodId = Long.valueOf(item.get("id").toString());
                int qty = Integer.valueOf(item.get("qty").toString());
                productService.reduceStock(prodId, qty);
            }
            Order order = new Order();
            order.setOrderNumber((String) orderData.get("orderId"));
            if(order.getOrderNumber() == null) order.setOrderNumber("nro-" + System.currentTimeMillis());
            order.setUserEmail((String) orderData.get("userEmail"));
            order.setTotalAmount(Double.valueOf(orderData.get("totalAmount").toString()));
            order.setStatus("Procesando");
            order.setDate(LocalDateTime.now());
            order.setShippingDetails(objectMapper.writeValueAsString(orderData.get("shippingDetails")));
            order.setCartItems(objectMapper.writeValueAsString(orderData.get("cartItems")));
            return orderRepository.save(order);
        } catch (Exception e) {
            throw new RuntimeException("Error al procesar la orden: " + e.getMessage());
        }
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAllByOrderByDateDesc();
    }

    
    public List<Order> getOrdersByUser(String email) {
        return orderRepository.findByUserEmailOrderByDateDesc(email);
    }

    public Order updateStatus(Long id, String newStatus) {
        Order order = orderRepository.findById(id).orElseThrow();
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }
}