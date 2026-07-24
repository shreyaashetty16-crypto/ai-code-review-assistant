package com.shreya.ai_code_review_assistant.repository;

import com.shreya.ai_code_review_assistant.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewRepository extends JpaRepository<Review, Long> {
}