// package com.examly.springapp.model;

// import lombok.AllArgsConstructor;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// import javax.persistence.*;
// import java.time.LocalDateTime;

// @Entity
// @Table(name = "payments")
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// public class Payment {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long paymentId;

//     @OneToOne
//     @JoinColumn(name = "registration_id")
//     private Registration registration;

//     private Double amount;

//     private String paymentMethod;

//     private String paymentStatus;

//     private String transactionId;

//     private LocalDateTime paymentDate;

//     @PrePersist
//     public void prePersist() {
//         this.paymentDate = LocalDateTime.now();
//     }
// }
