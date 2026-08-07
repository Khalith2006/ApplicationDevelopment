package com.examly.springapp.service;

import com.examly.springapp.dto.AnalyticsRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Analytics;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.AnalyticsRepository;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {

    @Autowired
    private AnalyticsRepository analyticsRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    public Analytics generateAnalytics(Long eventId, AnalyticsRequest request) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        if (event.getOrganizer().getRole() != Role.ORGANIZER
                && event.getOrganizer().getRole() != Role.SPEAKER
                && event.getOrganizer().getRole() != Role.ADMIN)
            throw new AccessDeniedException("Only ORGANIZER, SPEAKER, or ADMIN can generate analytics");
        Analytics analytics = new Analytics();
        analytics.setTotalParticipants(request.getTotalParticipants());
        analytics.setAttendees(request.getAttendees());
        analytics.setAverageRating(request.getAverageRating());
        analytics.setEvent(event);
        return analyticsRepository.save(analytics);
    }

    public List<Analytics> getAllAnalytics() {
        return analyticsRepository.findAll();
    }

    public Analytics getAnalyticsById(Long id) {
        return analyticsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Analytics not found"));
    }

    public Analytics updateAnalytics(Long id, AnalyticsRequest request) {
        Analytics existing = analyticsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Analytics not found"));
        existing.setTotalParticipants(request.getTotalParticipants());
        existing.setAttendees(request.getAttendees());
        existing.setAverageRating(request.getAverageRating());
        return analyticsRepository.save(existing);
    }

    public String deleteAnalytics(Long id) {
        analyticsRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Analytics not found"));
        analyticsRepository.deleteById(id);
        return "Analytics Deleted Successfully";
    }

    public Analytics getPersonalStats(Long userId) {
        userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return analyticsRepository.findAll().stream()
                .filter(a -> a.getEvent() != null
                        && a.getEvent().getOrganizer() != null
                        && a.getEvent().getOrganizer().getId().equals(userId))
                .findFirst().orElse(null);
    }

    public Analytics getSessionAnalytics(Long eventId, Long requestingUserId) {
        User user = userRepository.findById(requestingUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (user.getRole() != Role.SPEAKER && user.getRole() != Role.ORGANIZER && user.getRole() != Role.ADMIN)
            throw new AccessDeniedException("Only SPEAKER, ORGANIZER, or ADMIN can view session analytics");
        eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return analyticsRepository.findAll().stream()
                .filter(a -> a.getEvent() != null && a.getEvent().getEventId().equals(eventId))
                .findFirst().orElse(null);
    }

    public Analytics getEventAnalytics(Long eventId, Long requestingUserId) {
        User user = userRepository.findById(requestingUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (user.getRole() != Role.ORGANIZER && user.getRole() != Role.ADMIN)
            throw new AccessDeniedException("Only ORGANIZER or ADMIN can view event analytics");
        eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return analyticsRepository.findAll().stream()
                .filter(a -> a.getEvent() != null && a.getEvent().getEventId().equals(eventId))
                .findFirst().orElse(null);
    }
}
