package com.examly.springapp.controller;

import com.examly.springapp.model.PollVote;
import com.examly.springapp.service.PollVoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pollvotes")
@CrossOrigin("*")
public class PollVoteController {

    @Autowired
    private PollVoteService pollVoteService;

    @PostMapping("/vote")
    public PollVote vote(@RequestParam Long pollId,
                         @RequestParam Long userId,
                         @RequestParam String selectedOption) {
        return pollVoteService.vote(pollId, userId, selectedOption);
    }

    @GetMapping("/poll/{pollId}")
    public List<PollVote> getVotesByPoll(@PathVariable Long pollId) {
        return pollVoteService.getVotesByPoll(pollId);
    }

    @GetMapping
    public List<PollVote> getAllVotes() {
        return pollVoteService.getAllVotes();
    }

    @DeleteMapping("/{id}")
    public String deleteVote(@PathVariable Long id) {
        pollVoteService.deleteVote(id);
        return "Vote deleted successfully";
    }
}
