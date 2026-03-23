package com.softsuave.question.service;


import com.softsuave.question.dto.QuestionResponseDto;
import com.softsuave.question.dto.SubmitRequest;
import com.softsuave.question.model.Questions;
import com.softsuave.question.repository.QuestionRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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

    public ResponseEntity<List<Long>> getQuestionForQuiz(String category, Long numOfQuestion) {
        List<Long> questions = questionRepo.findRandomQuestionsByCategory(category,numOfQuestion);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }
    public ResponseEntity<List<QuestionResponseDto>> getQuestionsFromId(List<Long> ids){
        List<QuestionResponseDto> responseList = new ArrayList<>();
        List<Questions> questions = new ArrayList<>();
        for (Long id : ids){
            questions.add(questionRepo.findById(id).get());
        }
        for (Questions question : questions){
            responseList.add(new QuestionResponseDto(question.getId(),question.getCategory(),question.getQuestionTitle(),
                    question.getOption1(),question.getOption2(),question.getOption3(),question.getOption4()));
        }
        return new ResponseEntity<>(responseList, HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<SubmitRequest> requests) {

        int correct = 0;

        for (SubmitRequest submitRequest : requests){
            Questions question = questionRepo.findById(submitRequest.getId()).get();
            if((submitRequest.getAnswer()).equals(question.getAnswer())){
                correct++;
            }
        }
        return new ResponseEntity<>(correct,HttpStatus.OK);
    }
}
