package com.example.level_up_gamer_backend.controller;

import com.example.level_up_gamer_backend.model.User;
import com.example.level_up_gamer_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/admin/users")
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5175"})
public class AdminUserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public List<User> listarUsuarios() {
        return userService.getAllUsers();
    }

    @PatchMapping("/{id}/role")
    public ResponseEntity<?> cambiarRol(@PathVariable Long id, @RequestBody Map<String, String> body) {
        String newRole = body.get("role");
        userService.updateUserRole(id, newRole);
        return ResponseEntity.ok().body(Map.of("message", "Rol actualizado correctamente"));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<?> cambiarEstado(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        Boolean newStatus = body.get("active");
        userService.updateUserStatus(id, newStatus);
        return ResponseEntity.ok().body(Map.of("message", "Estado actualizado correctamente"));
    }
}