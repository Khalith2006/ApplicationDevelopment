package com.examly.springapp.service;

import com.examly.springapp.dto.CreateEventRequest;
import com.examly.springapp.dto.UpdateEventRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.EventStatus;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    public Event createEvent(Event event) {
        if (event.getOrganizer().getRole() != Role.ORGANIZER && event.getOrganizer().getRole() != Role.ADMIN)
            return null;
        event.setStatus(EventStatus.UPCOMING.toString());
        return eventRepository.save(event);
    }

    public Event createEvent(Long userId, CreateEventRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (user.getRole() != Role.ORGANIZER && user.getRole() != Role.ADMIN)
            throw new AccessDeniedException("Only ORGANIZER or ADMIN can create events");
        Event event = new Event();
        event.setTitle(request.getTitle());
        event.setDescription(request.getDescription());
        event.setEventDateTime(request.getEventDateTime());
        event.setEventLink(request.getEventLink());
        event.setCategory(request.getCategory());
        event.setOrganizer(user);
        event.setStatus(EventStatus.UPCOMING.toString());
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
    }

    public Event updateEvent(Long requestingUserId, Long eventId, UpdateEventRequest request) {
        User requester = userRepository.findById(requestingUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Event existing = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        if (requester.getRole() == Role.ADMIN ||
                (requester.getRole() == Role.ORGANIZER
                        && existing.getOrganizer().getId().equals(requestingUserId))) {
            existing.setTitle(request.getTitle());
            existing.setDescription(request.getDescription());
            existing.setEventDateTime(request.getEventDateTime());
            existing.setCategory(request.getCategory());
            existing.setEventLink(request.getEventLink());
            existing.setStatus(request.getStatus());
            return eventRepository.save(existing);
        }

        throw new AccessDeniedException("You are not authorized to update this event");
    }

    public String deleteEvent(Long requestingUserId, Long eventId) {
        User requester = userRepository.findById(requestingUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Event existing = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        if (requester.getRole() == Role.ADMIN ||
                (requester.getRole() == Role.ORGANIZER
                        && existing.getOrganizer().getId().equals(requestingUserId))) {
            eventRepository.deleteById(eventId);
            return "Event Deleted Successfully";
        }

        throw new AccessDeniedException("You are not authorized to delete this event");
    }

    public List<Event> getEventsByCategory(String category) {
        return eventRepository.findByCategory(category);
    }

    public List<Event> getEventsByStatus(String status) {
        return eventRepository.findByStatus(status);
    }
}
