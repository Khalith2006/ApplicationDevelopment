package com.examly.springapp.service;
import java.util.HashSet;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Event;
import com.examly.springapp.repository.EventRepository;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Event rsvpToEvent(Long id, String attendee) {

        Event event = eventRepository.findById(id).orElse(null);

        if (event == null) {
            return null;
        }

        if (event.getAttendees() == null) {
            event.setAttendees(new HashSet<>());
        }

        if (!event.getAttendees().contains(attendee)) {
            event.getAttendees().add(attendee);
        }

        return eventRepository.save(event);
    }
}
