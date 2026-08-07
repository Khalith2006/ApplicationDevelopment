package com.examly.springapp.model;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "analytics")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Analytics {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long analyticsId;

    private Integer totalParticipants;

    private Integer attendees;

    private Double averageRating;

    @OneToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;
}