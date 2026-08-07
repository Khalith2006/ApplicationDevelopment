package com.examly.springapp.controller;

import com.examly.springapp.dto.FeedbackRequest;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/feedbacks")
@CrossOrigin("*")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping("/{userId}/{eventId}")
    public Feedback submitFeedback(@PathVariable Long userId,
                                   @PathVariable Long eventId,
                                   @RequestBody FeedbackRequest request) {
        return feedbackService.submitFeedback(userId, eventId, request);
    }

    @GetMapping
    public List<Feedback> getAllFeedbacks() {
        return feedbackService.getAllFeedbacks();
    }

    @GetMapping("/{id}")
    public Feedback getFeedbackById(@PathVariable Long id) {
        return feedbackService.getFeedbackById(id);
    }

    @PutMapping("/{id}")
    public Feedback updateFeedback(@PathVariable Long id,
                                   @RequestBody FeedbackRequest request) {
        return feedbackService.updateFeedback(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteFeedback(@PathVariable Long id) {
        return feedbackService.deleteFeedback(id);
    }

    @GetMapping("/event/{eventId}")
    public List<Feedback> getFeedbackByEvent(@PathVariable Long eventId) {
        return feedbackService.getFeedbackByEvent(eventId);
    }

    @GetMapping("/participant/{userId}")
    public List<Feedback> getFeedbackByParticipant(@PathVariable Long userId) {
        return feedbackService.getFeedbackByParticipant(userId);
    }
}