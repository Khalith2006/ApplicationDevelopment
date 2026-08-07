package com.examly.springapp.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LiveSessionRequest {
    private String meetingLink;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}
