package com.examly.springapp.model;

import lombok.*;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "leads")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Lead {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long leadId;

    @ManyToOne
    @JoinColumn(name = "booth_id", nullable = false)
    private ExhibitionBooth booth;

    @ManyToOne
    @JoinColumn(name = "visitor_id", nullable = false)
    private User visitor;

    private String notes;
    private LocalDateTime capturedAt;

    @PrePersist
    public void prePersist() {
        this.capturedAt = LocalDateTime.now();
    }
}
