package com.examly.springapp.service;

import com.examly.springapp.dto.LiveSessionRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.LiveSession;
import com.examly.springapp.model.Role;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.LiveSessionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LiveSessionService {

    @Autowired
    private LiveSessionRepository liveSessionRepository;

    @Autowired
    private EventRepository eventRepository;

    public LiveSession scheduleSession(Long eventId, LiveSessionRequest request) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        if (event.getOrganizer().getRole() != Role.ORGANIZER
                && event.getOrganizer().getRole() != Role.SPEAKER
                && event.getOrganizer().getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only ORGANIZER, SPEAKER, or ADMIN can schedule sessions");
        }

        LiveSession session = new LiveSession();
        session.setMeetingLink(request.getMeetingLink());
        session.setStartTime(request.getStartTime());
        session.setEndTime(request.getEndTime());
        session.setEvent(event);

        return liveSessionRepository.save(session);
    }

    public List<LiveSession> getAllSessions() {
        return liveSessionRepository.findAll();
    }

    public LiveSession getSessionById(Long id) {
        return liveSessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Live session not found"));
    }

    public LiveSession updateSession(Long id, LiveSessionRequest request) {
        LiveSession existingSession = liveSessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Live session not found"));
        existingSession.setMeetingLink(request.getMeetingLink());
        existingSession.setStartTime(request.getStartTime());
        existingSession.setEndTime(request.getEndTime());
        return liveSessionRepository.save(existingSession);
    }

    public String deleteSession(Long id) {
        liveSessionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Live session not found"));
        liveSessionRepository.deleteById(id);
        return "Live Session Deleted Successfully";
    }
}
