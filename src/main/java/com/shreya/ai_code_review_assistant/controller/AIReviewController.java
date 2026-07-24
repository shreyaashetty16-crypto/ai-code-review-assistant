package com.shreya.ai_code_review_assistant.controller;

import com.shreya.ai_code_review_assistant.dto.ReviewRequest;
import com.shreya.ai_code_review_assistant.dto.ReviewResponse;
import com.shreya.ai_code_review_assistant.entity.Review;
import com.shreya.ai_code_review_assistant.service.GeminiService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/ai")
public class AIReviewController {

    private final GeminiService geminiService;

    public AIReviewController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    // Generate AI Review
    @PostMapping("/review")
    public ReviewResponse reviewCode(@RequestBody ReviewRequest request) {
        return geminiService.reviewCode(request);
    }

    // Upload Java/Python File
    @PostMapping("/upload")
    public ReviewResponse uploadFile(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        return geminiService.reviewUploadedFile(file);
    }

    // Get all review history
    @GetMapping("/history")
    public List<Review> getReviewHistory() {
        return geminiService.getAllReviews();
    }

    // Get review by ID
    @GetMapping("/history/{id}")
    public Review getReviewById(@PathVariable Long id) {
        return geminiService.getReviewById(id);
    }

    // Delete review by ID
    @DeleteMapping("/history/{id}")
    public String deleteReview(@PathVariable Long id) {
        return geminiService.deleteReview(id);
    }
}
