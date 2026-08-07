package com.examly.springapp.controller;

import com.examly.springapp.dto.CreateEventRequest;
import com.examly.springapp.dto.UpdateEventRequest;
import com.examly.springapp.model.Event;
import com.examly.springapp.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@CrossOrigin("*")
public class EventController {

    @Autowired
    private EventService eventService;

    // ORGANIZER or ADMIN only
    @PostMapping("/{userId}")
    public Event createEvent(@PathVariable Long userId,
                             @RequestBody CreateEventRequest request) {
        return eventService.createEvent(userId, request);
    }

    // All authenticated users
    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")
    public Event getEventById(@PathVariable Long id) {
        return eventService.getEventById(id);
    }

    // Only event owner ORGANIZER or ADMIN
    @PutMapping("/{requestingUserId}/{eventId}")
    public Event updateEvent(@PathVariable Long requestingUserId,
                             @PathVariable Long eventId,
                             @RequestBody UpdateEventRequest request) {
        return eventService.updateEvent(requestingUserId, eventId, request);
    }

    // Only event owner ORGANIZER or ADMIN
    @DeleteMapping("/{requestingUserId}/{eventId}")
    public String deleteEvent(@PathVariable Long requestingUserId,
                              @PathVariable Long eventId) {
        return eventService.deleteEvent(requestingUserId, eventId);
    }

    @GetMapping("/category/{category}")
    public List<Event> getEventsByCategory(@PathVariable String category) {
        return eventService.getEventsByCategory(category);
    }

    @GetMapping("/status/{status}")
    public List<Event> getEventsByStatus(@PathVariable String status) {
        return eventService.getEventsByStatus(status);
    }
}
