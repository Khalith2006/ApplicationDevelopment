package com.examly.springapp.controller;

import com.examly.springapp.dto.LiveSessionRequest;
import com.examly.springapp.model.LiveSession;
import com.examly.springapp.service.LiveSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/livesessions")
@CrossOrigin("*")
public class LiveSessionController {

    @Autowired
    private LiveSessionService liveSessionService;

    @PostMapping("/{eventId}")
    public LiveSession createLiveSession(@PathVariable Long eventId,
                                         @RequestBody LiveSessionRequest request) {
        return liveSessionService.scheduleSession(eventId, request);
    }

    @GetMapping
    public List<LiveSession> getAllLiveSessions() {
        return liveSessionService.getAllSessions();
    }

    @GetMapping("/{id}")
    public LiveSession getLiveSessionById(@PathVariable Long id) {
        return liveSessionService.getSessionById(id);
    }

    @PutMapping("/{id}")
    public LiveSession updateLiveSession(@PathVariable Long id,
                                         @RequestBody LiveSessionRequest request) {
        return liveSessionService.updateSession(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteLiveSession(@PathVariable Long id) {
        return liveSessionService.deleteSession(id);
    }
}
