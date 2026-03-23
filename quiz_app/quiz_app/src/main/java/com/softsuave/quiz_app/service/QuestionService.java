package com.softsuave.quiz_app.service;

import com.softsuave.quiz_app.model.Questions;
import com.softsuave.quiz_app.repository.QuestionRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Data
public class QuestionService{

    @Autowired
    QuestionRepository questionRepo;

    public ResponseEntity<List<Questions>> getAllQuestions() {
        try {
            List<Questions> response = questionRepo.findAll();
            return new ResponseEntity<>(response, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    public ResponseEntity<List<Questions>> getQuestionsByCategory(String category) {
        try{
            List<Questions> response = questionRepo.findByCategory(category);
            return new ResponseEntity<>(response, HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public ResponseEntity<Questions> addQuestion(Questions question) {
        try{
            questionRepo.save(question);
            return new ResponseEntity<>(question, HttpStatus.OK);
        }catch (Exception e){
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    public void deleteQuestion(Long id) {
        if (!questionRepo.existsById(id)) {
            throw new RuntimeException("Question not found with id: " + id);
        }
        questionRepo.deleteById(id);
    }
}
