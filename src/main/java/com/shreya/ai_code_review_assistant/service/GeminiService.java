package com.shreya.ai_code_review_assistant.service;

import com.shreya.ai_code_review_assistant.config.GroqConfig;
import com.shreya.ai_code_review_assistant.dto.ReviewRequest;
import com.shreya.ai_code_review_assistant.dto.ReviewResponse;
import com.shreya.ai_code_review_assistant.entity.Review;
import com.shreya.ai_code_review_assistant.repository.ReviewRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    private final WebClient webClient;
    private final GroqConfig groqConfig;
    private final ReviewRepository reviewRepository;

    public GeminiService(WebClient webClient,
                         GroqConfig groqConfig,
                         ReviewRepository reviewRepository) {

        this.webClient = webClient;
        this.groqConfig = groqConfig;
        this.reviewRepository = reviewRepository;
    }

    // AI Code Review
    public ReviewResponse reviewCode(ReviewRequest request) {

        String prompt = """
                You are a Senior Software Engineer.

                Review the following %s code.

                Code:
                %s

                Give:
                1. Bugs
                2. Security Issues
                3. Performance Improvements
                4. Best Practices
                5. Code Quality Score out of 100
                """
                .formatted(request.getLanguage(), request.getCode());

        Map<String, Object> message = new HashMap<>();
        message.put("role", "user");
        message.put("content", prompt);

        Map<String, Object> body = new HashMap<>();
        body.put("model", "llama-3.1-8b-instant");
        body.put("messages", List.of(message));

        Map<String, Object> response = webClient.post()
                .uri("https://api.groq.com/openai/v1/chat/completions")
                .header(HttpHeaders.AUTHORIZATION,
                        "Bearer " + groqConfig.getApiKey())
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(body)
                .retrieve()
                .onStatus(
                        status -> status.isError(),
                        clientResponse -> clientResponse.bodyToMono(String.class)
                                .flatMap(errorBody -> {
                                    System.out.println("GROQ ERROR: " + errorBody);
                                    return Mono.error(new RuntimeException(errorBody));
                                })
                )
                .bodyToMono(Map.class)
                .block();

        List<Map<String, Object>> choices =
                (List<Map<String, Object>>) response.get("choices");

        Map<String, Object> firstChoice = choices.get(0);

        Map<String, Object> messageResponse =
                (Map<String, Object>) firstChoice.get("message");

        String aiReview = (String) messageResponse.get("content");

        Review review = new Review();
        review.setLanguage(request.getLanguage());
        review.setCode(request.getCode());
        review.setReview(aiReview);

        reviewRepository.save(review);

        ReviewResponse reviewResponse = new ReviewResponse();
        reviewResponse.setLanguage(request.getLanguage());
        reviewResponse.setModel("llama-3.1-8b-instant");
        reviewResponse.setReview(aiReview);

        return reviewResponse;
    }

    // Upload Java/Python File
    public ReviewResponse reviewUploadedFile(MultipartFile file)
            throws IOException {

        String fileName = file.getOriginalFilename();

        if (fileName == null ||
                (!fileName.endsWith(".java")
                        && !fileName.endsWith(".py"))) {

            throw new RuntimeException(
                    "Only .java and .py files are supported"
            );
        }

        String code = new String(file.getBytes());

        String language = fileName.endsWith(".java") ? "Java" : "Python";

        ReviewRequest request = new ReviewRequest();
        request.setCode(code);
        request.setLanguage(language);
        request.setModel("llama-3.1-8b-instant");

        return reviewCode(request);
    }

    // Get all reviews
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    // Get review by ID
    public Review getReviewById(Long id) {
        return reviewRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Review not found with ID: " + id));
    }

    // Delete review by ID
    public String deleteReview(Long id) {

        if (!reviewRepository.existsById(id)) {
            throw new RuntimeException("Review not found with ID: " + id);
        }

        reviewRepository.deleteById(id);

        return "Review deleted successfully.";
    }
}