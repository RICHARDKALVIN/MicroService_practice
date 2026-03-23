package com.softsuave.quiz_app.dto;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class QuestionResponseDto {
    private Long id;

    private String category;

    private String questionTitle;

    private String option1;

    private String option2;

    private String option3;

    private String option4;


}
