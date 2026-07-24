package com.shreya.ai_code_review_assistant.service;

import com.shreya.ai_code_review_assistant.dto.ReviewRequest;
import com.shreya.ai_code_review_assistant.dto.ReviewResponse;
import org.springframework.stereotype.Service;

@Service
public class AIReviewService {

    private final GeminiService geminiService;

    public AIReviewService(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    public ReviewResponse reviewCode(ReviewRequest request) {
        return geminiService.reviewCode(request);
    }
}