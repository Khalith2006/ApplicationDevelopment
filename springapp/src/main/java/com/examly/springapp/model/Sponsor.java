package com.examly.springapp.model;

import lombok.*;
import javax.persistence.*;

@Entity
@Table(name = "sponsors")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Sponsor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long sponsorId;

    private String sponsorName;
    private String companyName;
    private String email;
    private String phone;
    private Double sponsorshipAmount;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
}
