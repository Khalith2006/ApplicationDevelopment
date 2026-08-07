package com.examly.springapp.controller;

import com.examly.springapp.dto.AnalyticsRequest;
import com.examly.springapp.model.Analytics;
import com.examly.springapp.service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin("*")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @PostMapping("/{eventId}")
    public Analytics generateAnalytics(@PathVariable Long eventId,
                                       @RequestBody AnalyticsRequest request) {
        return analyticsService.generateAnalytics(eventId, request);
    }

    @GetMapping
    public List<Analytics> getAllAnalytics() {
        return analyticsService.getAllAnalytics();
    }

    @GetMapping("/{id}")
    public Analytics getAnalyticsById(@PathVariable Long id) {
        return analyticsService.getAnalyticsById(id);
    }

    @PutMapping("/{id}")
    public Analytics updateAnalytics(@PathVariable Long id,
                                     @RequestBody AnalyticsRequest request) {
        return analyticsService.updateAnalytics(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteAnalytics(@PathVariable Long id) {
        return analyticsService.deleteAnalytics(id);
    }

    // Personal Stats — all roles
    @GetMapping("/personal/{userId}")
    public Analytics getPersonalStats(@PathVariable Long userId) {
        return analyticsService.getPersonalStats(userId);
    }

    // Session Analytics — SPEAKER(Own), ORGANIZER(Event), ADMIN
    @GetMapping("/session/{eventId}/{userId}")
    public Analytics getSessionAnalytics(@PathVariable Long eventId,
                                         @PathVariable Long userId) {
        return analyticsService.getSessionAnalytics(eventId, userId);
    }

    // Event Analytics — ORGANIZER(Own), ADMIN
    @GetMapping("/event/{eventId}/{userId}")
    public Analytics getEventAnalytics(@PathVariable Long eventId,
                                       @PathVariable Long userId) {
        return analyticsService.getEventAnalytics(eventId, userId);
    }
}
