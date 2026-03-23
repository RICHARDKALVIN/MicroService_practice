package com.softsuave.quiz_app.repository;

import com.softsuave.quiz_app.model.Questions;
import com.softsuave.quiz_app.model.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuizRepository extends JpaRepository<Quiz,Long> {
}
