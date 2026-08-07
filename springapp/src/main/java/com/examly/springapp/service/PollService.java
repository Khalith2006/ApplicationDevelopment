package com.examly.springapp.service;

import com.examly.springapp.dto.PollRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.Poll;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.PollRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PollService {

    @Autowired
    private PollRepository pollRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    public Poll createPoll(Long userId, Long eventId, PollRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (user.getRole() != Role.SPEAKER && user.getRole() != Role.ORGANIZER
                && user.getRole() != Role.MODERATOR && user.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only SPEAKER, ORGANIZER, MODERATOR, or ADMIN can create polls");
        }
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        Poll poll = new Poll();
        poll.setQuestion(request.getQuestion());
        poll.setOption1(request.getOption1());
        poll.setOption2(request.getOption2());
        poll.setOption3(request.getOption3());
        poll.setOption4(request.getOption4());
        poll.setEvent(event);
        return pollRepository.save(poll);
    }

    public List<Poll> getAllPolls() {
        return pollRepository.findAll();
    }

    public Poll getPollById(Long id) {
        return pollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
    }

    public Poll updatePoll(Long id, PollRequest request) {
        Poll existingPoll = pollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
        existingPoll.setQuestion(request.getQuestion());
        existingPoll.setOption1(request.getOption1());
        existingPoll.setOption2(request.getOption2());
        existingPoll.setOption3(request.getOption3());
        existingPoll.setOption4(request.getOption4());
        return pollRepository.save(existingPoll);
    }

    public String deletePoll(Long id) {
        pollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
        pollRepository.deleteById(id);
        return "Poll Deleted Successfully";
    }

    public List<Poll> getPollsByEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return pollRepository.findByEvent(event);
    }

}
