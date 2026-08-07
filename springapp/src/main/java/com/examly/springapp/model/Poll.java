package com.examly.springapp.model;

import lombok.*;

import javax.persistence.*;

@Entity
@Table(name = "polls")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Poll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long pollId;

    @Column(nullable = false)
    private String question;

    @Column(nullable = false)
    private String option1;

    @Column(nullable = false)
    private String option2;

    private String option3;

    private String option4;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;
}