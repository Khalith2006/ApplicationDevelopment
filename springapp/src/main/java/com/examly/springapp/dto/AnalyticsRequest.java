package com.examly.springapp.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyticsRequest {
    private Integer totalParticipants;
    private Integer attendees;
    private Double averageRating;
}
