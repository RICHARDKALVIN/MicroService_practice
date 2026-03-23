package com.softsuave.quiz_app.dto;

import lombok.Data;

@Data
public class SubmitRequest {
    private Long id;
    private String answer;
}
