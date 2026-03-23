package com.softsuave.Quiz_Service.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class QuestionRequestDto {

    @NotBlank(message = "Category is required")
    private String category;

    @NotBlank(message = "Question title is required")
    private String questionTitle;

    @NotBlank(message = "Option1 is required")
    private String option1;

    @NotBlank(message = "Option2 is required")
    private String option2;

    @NotBlank(message = "Option3 is required")
    private String option3;

    @NotBlank(message = "Option4 is required")
    private String option4;

    @NotBlank(message = "Answer is required")
    private String answer;
}
