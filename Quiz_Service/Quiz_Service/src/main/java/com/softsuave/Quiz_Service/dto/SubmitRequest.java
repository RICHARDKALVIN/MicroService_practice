package com.softsuave.Quiz_Service.dto;

import lombok.Data;

@Data
public class SubmitRequest {
    private Long id;
    private String answer;
}
