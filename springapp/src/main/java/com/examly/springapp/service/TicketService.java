// package com.examly.springapp.service;

// import com.examly.springapp.model.Ticket;
// import com.examly.springapp.repository.TicketRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class TicketService {

//     @Autowired
//     private TicketRepository ticketRepository;

//     public Ticket saveTicket(Ticket ticket) {
//         return ticketRepository.save(ticket);
//     }

//     public List<Ticket> getAllTickets() {
//         return ticketRepository.findAll();
//     }

//     public Ticket getTicketById(Long id) {
//         return ticketRepository.findById(id).orElse(null);
//     }

//     public Ticket updateTicket(Long id, Ticket ticket) {
//         Ticket existing = ticketRepository.findById(id).orElse(null);
//         if (existing != null) {
//             existing.setTicketType(ticket.getTicketType());
//             existing.setPrice(ticket.getPrice());
//             existing.setQuantity(ticket.getQuantity());
//             existing.setEvent(ticket.getEvent());
//             return ticketRepository.save(existing);
//         }
//         return null;
//     }

//     public void deleteTicket(Long id) {
//         ticketRepository.deleteById(id);
//     }
// }
