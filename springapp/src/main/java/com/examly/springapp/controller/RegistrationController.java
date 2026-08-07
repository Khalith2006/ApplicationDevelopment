package com.examly.springapp.controller;

import com.examly.springapp.model.Registration;
import com.examly.springapp.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
@CrossOrigin("*")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/{userId}/{eventId}")
    public Registration registerForEvent(@PathVariable Long userId,
                                         @PathVariable Long eventId) {
        return registrationService.registerEvent(userId, eventId);
    }

    @GetMapping
    public List<Registration> getAllRegistrations() {
        return registrationService.getAllRegistrations();
    }

    @GetMapping("/{id}")
    public Registration getRegistrationById(@PathVariable Long id) {
        return registrationService.getRegistrationById(id);
    }

    @PutMapping("/cancel/{id}")
    public Registration cancelRegistration(@PathVariable Long id) {
        return registrationService.cancelRegistration(id);
    }

    @DeleteMapping("/{id}")
    public String deleteRegistration(@PathVariable Long id) {
        return registrationService.deleteRegistration(id);
    }
}