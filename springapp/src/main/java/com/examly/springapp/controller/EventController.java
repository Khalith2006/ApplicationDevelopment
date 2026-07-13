
package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Event;
import com.examly.springapp.service.EventService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/events")
@Tag(
    name = "Event Controller",
    description = "APIs for Event Management"
)
public class EventController {

    @Autowired
    private EventService eventService;

    @GetMapping
    @Operation(
        summary = "Get All Events",
        description = "Fetch all available events"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Events fetched successfully")
    })
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @PostMapping
    @Operation(
        summary = "Create Event",
        description = "Create a new event"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Event created successfully")
    })
    public Event createEvent(@RequestBody Event event) {
        return eventService.createEvent(event);
    }

    @PostMapping("/{id}/rsvp")
    @Operation(
        summary = "RSVP Event",
        description = "Register an attendee for an event"
    )
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "RSVP successful"),
        @ApiResponse(responseCode = "404", description = "Event not found")
    })
    public Event rsvpToEvent(
            @Parameter(description = "Event ID", required = true)
            @PathVariable Long id,

            @Parameter(description = "Attendee Name", required = true)
            @RequestParam String attendee) {

        return eventService.rsvpToEvent(id, attendee);
    }
}