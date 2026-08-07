package com.examly.springapp.controller;

import com.examly.springapp.dto.UpdateUserRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private EventRepository eventRepository;

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @PutMapping("/{requestingUserId}/{id}")
    public User updateUser(@PathVariable Long requestingUserId,
                           @PathVariable Long id,
                           @RequestBody UpdateUserRequest request) {
        User requester = userService.getUserById(requestingUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (requester.getRole() != Role.ORGANIZER
                && requester.getRole() != Role.MODERATOR
                && requester.getRole() != Role.ADMIN)
            throw new AccessDeniedException("You are not authorized to update users");
        User target = userService.getUserById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        target.setName(request.getName());
        target.setEmail(request.getEmail());
        return userService.updateUser(target);
    }

    @DeleteMapping("/{requestingUserId}/{id}")
    public String deleteUser(@PathVariable Long requestingUserId,
                             @PathVariable Long id) {
        User requester = userService.getUserById(requestingUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (requester.getRole() != Role.ADMIN)
            throw new AccessDeniedException("Only ADMIN can delete users");
        userService.deleteUser(id);
        return "User Deleted Successfully";
    }

    @PutMapping("/{requestingUserId}/{targetUserId}/assign-role")
    public String assignRole(@PathVariable Long requestingUserId,
                             @PathVariable Long targetUserId,
                             @RequestParam Role role,
                             @RequestParam(required = false) Long eventId) {

        User requester = userService.getUserById(requestingUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        User target = userService.getUserById(targetUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        if (requester.getRole() == Role.ADMIN) {
            target.setRole(role);
            userService.updateUser(target);
            return "Role " + role + " assigned to user " + targetUserId + " successfully";
        }

        if (requester.getRole() == Role.ORGANIZER) {
            if (role != Role.SPEAKER && role != Role.MODERATOR)
                throw new AccessDeniedException("Organizer can only assign SPEAKER or MODERATOR roles");

            if (eventId == null)
                throw new IllegalArgumentException("eventId is required for Organizer role assignment");

            Event event = eventRepository.findById(eventId)
                    .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

            if (!event.getOrganizer().getId().equals(requestingUserId))
                throw new AccessDeniedException("You can only assign roles for your own events");

            boolean isRegistered = event.getRegistrations().stream()
                    .anyMatch(r -> r.getParticipant().getId().equals(targetUserId));
            if (!isRegistered)
                throw new IllegalArgumentException("Target user is not registered in your event");

            target.setRole(role);
            userService.updateUser(target);
            return "Role " + role + " assigned to user " + targetUserId + " for event " + eventId + " successfully";
        }

        throw new AccessDeniedException("Only ADMIN or ORGANIZER can assign roles");
    }
}
