package com.examly.springapp.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateEventRequest {

    private String title;
    private String description;
    private LocalDateTime eventDateTime;
    private String eventLink;
    private String category;
    private String status;
}
