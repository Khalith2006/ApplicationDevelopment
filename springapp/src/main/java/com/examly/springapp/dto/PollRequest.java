package com.examly.springapp.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PollRequest {
    private String question;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
}
