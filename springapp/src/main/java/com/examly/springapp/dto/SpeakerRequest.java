package com.examly.springapp.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SpeakerRequest {
    private String name;
    private String email;
    private String phone;
    private String designation;
    private String bio;
    private String organization;
    private String expertise;
    private Long eventId;
}
