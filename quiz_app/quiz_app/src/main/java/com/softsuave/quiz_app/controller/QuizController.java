package com.softsuave.quiz_app.controller;

import com.softsuave.quiz_app.dto.QuestionResponseDto;
import com.softsuave.quiz_app.dto.SubmitRequest;
import com.softsuave.quiz_app.model.Quiz;
import com.softsuave.quiz_app.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category , @RequestParam int numQ , @RequestParam String title){
        return quizService.createQuiz(category,numQ,title);
    }
    @GetMapping("/get/{id}")
    public ResponseEntity<List<QuestionResponseDto>> getQuizQuestions(@PathVariable Long id){
        return quizService.getQuizQuestions(id);
    }
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Long id, @RequestBody List<SubmitRequest> requests){
        return quizService.calculateResult(id,requests);
    }
}
