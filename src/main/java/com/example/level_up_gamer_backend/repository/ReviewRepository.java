package com.example.level_up_gamer_backend.repository;

import com.example.level_up_gamer_backend.model.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    
    List<Review> findAllByOrderByDateDesc();
}