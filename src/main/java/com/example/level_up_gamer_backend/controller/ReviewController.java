package com.example.level_up_gamer_backend.controller;

import com.example.level_up_gamer_backend.model.Review;
import com.example.level_up_gamer_backend.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reviews")
@CrossOrigin(origins = "http://localhost:5173")
public class ReviewController {

    @Autowired
    private ReviewService service;

    @GetMapping
    public List<Review> listar() {
        return service.getAllReviews();
    }

    @PostMapping
    public Review crear(@RequestBody Review review) {
        return service.saveReview(review);
    }
}