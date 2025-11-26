package com.example.level_up_gamer_backend.service;

import com.example.level_up_gamer_backend.model.Review;
import com.example.level_up_gamer_backend.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository repository;

    public List<Review> getAllReviews() {
        return repository.findAllByOrderByDateDesc();
    }

    public Review saveReview(Review review) {
        review.setDate(LocalDateTime.now()); 
        return repository.save(review);
    }
}