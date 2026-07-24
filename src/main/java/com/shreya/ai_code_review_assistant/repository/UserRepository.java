package com.shreya.ai_code_review_assistant.repository;

import com.shreya.ai_code_review_assistant.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
