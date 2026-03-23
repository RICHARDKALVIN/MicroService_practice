package com.softsuave.question.controller;
import com.softsuave.question.dto.QuestionRequestDto;
import com.softsuave.question.dto.QuestionResponseDto;
import com.softsuave.question.dto.SubmitRequest;
import com.softsuave.question.model.Questions;
import com.softsuave.question.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {
    @Autowired
    private QuestionService questionService;

    @GetMapping("/allQuestions")
    public ResponseEntity<List<Questions>> getAllQuestions(){
        return questionService.getAllQuestions();
    }
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Questions>> getByCategory(@PathVariable String category) {
        return questionService.getQuestionsByCategory(category);
    }

    @PostMapping
    public ResponseEntity<Questions> addQuestion(@RequestBody QuestionRequestDto dto) {
        Questions question = new Questions();
        question.setCategory(dto.getCategory());
        question.setQuestionTitle(dto.getQuestionTitle());
        question.setOption1(dto.getOption1());
        question.setOption2(dto.getOption2());
        question.setOption3(dto.getOption3());
        question.setOption4(dto.getOption4());
        question.setAnswer(dto.getAnswer());

        return questionService.addQuestion(question);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteQuestion(@PathVariable Long id) {
        questionService.deleteQuestion(id);
        return new ResponseEntity<>("Deleted", HttpStatus.OK);
    }
    @GetMapping("generate")
    public ResponseEntity<List<Long>> getQuestionForQuiz(@RequestParam String categoryName,@RequestParam Long numQuestion){
        return questionService.getQuestionForQuiz(categoryName, numQuestion);
    }

    @PostMapping("getQuestions")
    public ResponseEntity<List<QuestionResponseDto>> getQuestionsFromId(@RequestBody List<Long> ids){
        return questionService.getQuestionsFromId(ids);
    }
    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<SubmitRequest> requests){
        return questionService.getScore(requests);
    }


}
