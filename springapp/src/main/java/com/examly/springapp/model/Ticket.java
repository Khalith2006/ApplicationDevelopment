// package com.examly.springapp.model;

// import lombok.AllArgsConstructor;
// import lombok.Data;
// import lombok.NoArgsConstructor;

// import javax.persistence.*;

// @Entity
// @Table(name = "tickets")
// @Data
// @NoArgsConstructor
// @AllArgsConstructor
// public class Ticket {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long ticketId;

//     private String ticketType;

//     private Double price;

//     private Integer quantity;

//     @ManyToOne
//     @JoinColumn(name = "event_id")
//     private Event event;
// }
