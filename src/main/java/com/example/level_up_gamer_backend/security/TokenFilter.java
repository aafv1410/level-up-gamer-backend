package com.example.level_up_gamer_backend.security;

import com.example.level_up_gamer_backend.model.User;
import com.example.level_up_gamer_backend.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

@Component
public class TokenFilter extends OncePerRequestFilter {

    @Autowired
    private UserRepository userRepository;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        
        String authHeader = request.getHeader("Authorization");

        
        if (authHeader != null && authHeader.startsWith("Bearer TOKEN_JWT_SIMULADO_")) {
            try {
                
                String userIdStr = authHeader.replace("Bearer TOKEN_JWT_SIMULADO_", "");
                Long userId = Long.parseLong(userIdStr);

                
                User user = userRepository.findById(userId).orElse(null);

                if (user != null) {
                    
                    SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + user.getRole().toUpperCase());
                    List<SimpleGrantedAuthority> authorities = Collections.singletonList(authority);

                    
                    UsernamePasswordAuthenticationToken authentication = 
                        new UsernamePasswordAuthenticationToken(user.getEmail(), null, authorities);

                    
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            } catch (Exception e) {
                
                System.out.println("Error procesando token simulado: " + e.getMessage());
            }
        }

        
        filterChain.doFilter(request, response);
    }
}