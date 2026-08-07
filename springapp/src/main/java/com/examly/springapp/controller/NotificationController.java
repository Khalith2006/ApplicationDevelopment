package com.examly.springapp.controller;

import com.examly.springapp.dto.NotificationRequest;
import com.examly.springapp.model.Notification;
import com.examly.springapp.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin("*")
public class NotificationController {

    @Autowired
    private NotificationService notificationService;

    @PostMapping("/{userId}/{eventId}")
    public Notification sendNotification(@PathVariable Long userId,
                                         @PathVariable Long eventId,
                                         @RequestBody NotificationRequest request) {
        return notificationService.sendNotification(userId, eventId, request);
    }

    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }

    @GetMapping("/{id}")
    public Notification getNotificationById(@PathVariable Long id) {
        return notificationService.getNotificationById(id);
    }

    @PutMapping("/{id}/read")
    public Notification markAsRead(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNotification(@PathVariable Long id) {
        return notificationService.deleteNotification(id);
    }

    @GetMapping("/event/{eventId}")
    public List<Notification> getNotificationsByEvent(@PathVariable Long eventId) {
        return notificationService.getNotificationsByEvent(eventId);
    }
}