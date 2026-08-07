// package com.examly.springapp.controller;

// import com.examly.springapp.model.Ticket;
// import com.examly.springapp.service.TicketService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/tickets")
// @CrossOrigin("*")
// public class TicketController {

//     @Autowired
//     private TicketService ticketService;

//     @PostMapping
//     public Ticket saveTicket(@RequestBody Ticket ticket) {
//         return ticketService.saveTicket(ticket);
//     }

//     @GetMapping
//     public List<Ticket> getAllTickets() {
//         return ticketService.getAllTickets();
//     }

//     @GetMapping("/{id}")
//     public Ticket getTicketById(@PathVariable Long id) {
//         return ticketService.getTicketById(id);
//     }

//     @PutMapping("/{id}")
//     public Ticket updateTicket(@PathVariable Long id, @RequestBody Ticket ticket) {
//         return ticketService.updateTicket(id, ticket);
//     }

//     @DeleteMapping("/{id}")
//     public String deleteTicket(@PathVariable Long id) {
//         ticketService.deleteTicket(id);
//         return "Ticket deleted successfully";
//     }
// }
