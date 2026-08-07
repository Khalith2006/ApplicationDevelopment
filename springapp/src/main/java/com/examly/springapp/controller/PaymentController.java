// package com.examly.springapp.controller;

// import com.examly.springapp.model.Payment;
// import com.examly.springapp.service.PaymentService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/api/payments")
// @CrossOrigin("*")
// public class PaymentController {

//     @Autowired
//     private PaymentService paymentService;

//     @PostMapping
//     public Payment savePayment(@RequestBody Payment payment) {
//         return paymentService.savePayment(payment);
//     }

//     @GetMapping
//     public List<Payment> getAllPayments() {
//         return paymentService.getAllPayments();
//     }

//     @GetMapping("/{id}")
//     public Payment getPaymentById(@PathVariable Long id) {
//         return paymentService.getPaymentById(id);
//     }

//     @PutMapping("/{id}")
//     public Payment updatePayment(@PathVariable Long id, @RequestBody Payment payment) {
//         return paymentService.updatePayment(id, payment);
//     }

//     @DeleteMapping("/{id}")
//     public String deletePayment(@PathVariable Long id) {
//         paymentService.deletePayment(id);
//         return "Payment deleted successfully";
//     }
// }
