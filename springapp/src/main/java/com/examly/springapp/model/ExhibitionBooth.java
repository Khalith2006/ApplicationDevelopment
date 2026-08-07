package com.examly.springapp.model;

import lombok.*;
import javax.persistence.*;

@Entity
@Table(name = "exhibition_booths")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ExhibitionBooth {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long boothId;

    private String boothName;
    private String companyName;
    private String description;
    private String location;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
}
