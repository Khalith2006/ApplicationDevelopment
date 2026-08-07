// package com.examly.springapp.service;

// import com.examly.springapp.model.Payment;
// import com.examly.springapp.repository.PaymentRepository;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Service;

// import java.util.List;

// @Service
// public class PaymentService {

//     @Autowired
//     private PaymentRepository paymentRepository;

//     public Payment savePayment(Payment payment) {
//         return paymentRepository.save(payment);
//     }

//     public List<Payment> getAllPayments() {
//         return paymentRepository.findAll();
//     }

//     public Payment getPaymentById(Long id) {
//         return paymentRepository.findById(id).orElse(null);
//     }

//     public Payment updatePayment(Long id, Payment payment) {
//         Payment existing = paymentRepository.findById(id).orElse(null);
//         if (existing != null) {
//             existing.setRegistration(payment.getRegistration());
//             existing.setAmount(payment.getAmount());
//             existing.setPaymentMethod(payment.getPaymentMethod());
//             existing.setPaymentStatus(payment.getPaymentStatus());
//             existing.setTransactionId(payment.getTransactionId());
//             return paymentRepository.save(existing);
//         }
//         return null;
//     }

//     public void deletePayment(Long id) {
//         paymentRepository.deleteById(id);
//     }
// }
