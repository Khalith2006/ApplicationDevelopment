package com.examly.springapp.service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Poll;
import com.examly.springapp.model.PollVote;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.PollRepository;
import com.examly.springapp.repository.PollVoteRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollVoteService {

    @Autowired
    private PollVoteRepository pollVoteRepository;

    @Autowired
    private PollRepository pollRepository;

    @Autowired
    private UserRepository userRepository;

    public PollVote vote(Long pollId, Long userId, String selectedOption) {
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (pollVoteRepository.existsByPollAndUser(poll, user))
            throw new IllegalArgumentException("User has already voted on this poll");
        PollVote vote = new PollVote();
        vote.setPoll(poll);
        vote.setUser(user);
        vote.setSelectedOption(selectedOption);
        return pollVoteRepository.save(vote);
    }

    public List<PollVote> getVotesByPoll(Long pollId) {
        Poll poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
        return pollVoteRepository.findByPoll(poll);
    }

    public List<PollVote> getAllVotes() {
        return pollVoteRepository.findAll();
    }

    public void deleteVote(Long id) {
        pollVoteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vote not found"));
        pollVoteRepository.deleteById(id);
    }
}
