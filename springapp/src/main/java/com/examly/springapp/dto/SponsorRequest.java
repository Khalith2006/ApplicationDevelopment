package com.examly.springapp.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SponsorRequest {

    private String sponsorName;
    private String companyName;
    private String email;
    private String phone;
    private Double sponsorshipAmount;
    private Long eventId;
}
