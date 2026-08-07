package com.examly.springapp.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExhibitionBoothRequest {
    private String boothName;
    private String companyName;
    private String description;
    private String location;
    private Long eventId;
}
