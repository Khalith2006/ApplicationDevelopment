package com.examly.springapp.service;

import com.examly.springapp.dto.FeedbackRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.Feedback;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.FeedbackRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    public Feedback submitFeedback(Long userId, Long eventId, FeedbackRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        Feedback feedback = new Feedback();
        feedback.setRating(request.getRating());
        feedback.setComments(request.getComments());
        feedback.setParticipant(user);
        feedback.setEvent(event);
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAll();
    }

    public Feedback getFeedbackById(Long id) {
        return feedbackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found"));
    }

    public Feedback updateFeedback(Long id, FeedbackRequest request) {
        Feedback existingFeedback = feedbackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found"));
        existingFeedback.setRating(request.getRating());
        existingFeedback.setComments(request.getComments());
        return feedbackRepository.save(existingFeedback);
    }

    public String deleteFeedback(Long id) {
        feedbackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Feedback not found"));
        feedbackRepository.deleteById(id);
        return "Feedback Deleted Successfully";
    }

    public List<Feedback> getFeedbackByEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return feedbackRepository.findByEvent(event);
    }

    public List<Feedback> getFeedbackByParticipant(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return feedbackRepository.findByParticipant(user);
    }

}
