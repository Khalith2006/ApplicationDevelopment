package com.examly.springapp.controller;

import com.examly.springapp.dto.PollRequest;
import com.examly.springapp.model.Poll;
import com.examly.springapp.service.PollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/polls")
@CrossOrigin("*")
public class PollController {

    @Autowired
    private PollService pollService;

    @PostMapping("/{userId}/{eventId}")
    public Poll createPoll(@PathVariable Long userId,
                           @PathVariable Long eventId,
                           @RequestBody PollRequest request) {
        return pollService.createPoll(userId, eventId, request);
    }

    @GetMapping
    public List<Poll> getAllPolls() {
        return pollService.getAllPolls();
    }

    @GetMapping("/{id}")
    public Poll getPollById(@PathVariable Long id) {
        return pollService.getPollById(id);
    }

    @PutMapping("/{id}")
    public Poll updatePoll(@PathVariable Long id,
                           @RequestBody PollRequest request) {
        return pollService.updatePoll(id, request);
    }

    @DeleteMapping("/{id}")
    public String deletePoll(@PathVariable Long id) {
        return pollService.deletePoll(id);
    }

    @GetMapping("/event/{eventId}")
    public List<Poll> getPollsByEvent(@PathVariable Long eventId) {
        return pollService.getPollsByEvent(eventId);
    }
}