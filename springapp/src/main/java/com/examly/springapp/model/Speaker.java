package com.examly.springapp.model;

import lombok.*;
import javax.persistence.*;

@Entity
@Table(name = "speakers")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Speaker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long speakerId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    private String phone;
    private String designation;

    @Column(length = 1000)
    private String bio;

    private String organization;
    private String expertise;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;
}
