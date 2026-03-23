package com.softsuave.quiz_app.service;

import com.softsuave.quiz_app.dto.QuestionResponseDto;
import com.softsuave.quiz_app.dto.SubmitRequest;
import com.softsuave.quiz_app.model.Questions;
import com.softsuave.quiz_app.model.Quiz;
import com.softsuave.quiz_app.repository.QuestionRepository;
import com.softsuave.quiz_app.repository.QuizRepository;
import lombok.Data;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Data
public class QuizService {
    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title){

        List<Questions> questions = questionRepository.findRandomQuestionsByCategory(category,numQ);
        Quiz quiz = new Quiz();

        quiz.setTitle(title);
        quiz.setQuestions(questions);
        quizRepository.save(quiz);
        String response = "Created";
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    public ResponseEntity<List<QuestionResponseDto>> getQuizQuestions(Long quizId){
        Optional<Quiz> quiz = quizRepository.findById(quizId);
        List<Questions> questions = quiz.get().getQuestions();
        List<QuestionResponseDto> list = new ArrayList<>();
        for (Questions question : questions){
            list.add(new QuestionResponseDto(question.getId(),question.getCategory(),question.getQuestionTitle(),question.getOption1(),question.getOption2(),question.getOption3(),question.getOption4()));
        }
        return new ResponseEntity<>(list,HttpStatus.OK);
    }
    public ResponseEntity<Integer> calculateResult(Long quizId,List<SubmitRequest> requests){
        Optional<Quiz> quiz = quizRepository.findById(quizId);
        List<Questions> questions = quiz.get().getQuestions();
        int correct = 0;
        int i = 0;
        for (SubmitRequest submitRequest : requests){
            if((submitRequest.getAnswer()).equals(questions.get(i).getAnswer())){
                correct++;
            }
            i++;
        }
        return new ResponseEntity<>(correct,HttpStatus.OK);
    }

}
