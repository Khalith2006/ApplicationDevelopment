package com.examly.springapp.service;

import com.examly.springapp.dto.SpeakerRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.Speaker;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.SpeakerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SpeakerService {

    @Autowired
    private SpeakerRepository speakerRepository;

    @Autowired
    private EventRepository eventRepository;

    public Speaker saveSpeaker(SpeakerRequest request) {
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        Speaker speaker = new Speaker();
        speaker.setName(request.getName());
        speaker.setEmail(request.getEmail());
        speaker.setPhone(request.getPhone());
        speaker.setDesignation(request.getDesignation());
        speaker.setBio(request.getBio());
        speaker.setOrganization(request.getOrganization());
        speaker.setExpertise(request.getExpertise());
        speaker.setEvent(event);
        return speakerRepository.save(speaker);
    }

    public List<Speaker> getAllSpeakers() {
        return speakerRepository.findAll();
    }

    public Speaker getSpeakerById(Long id) {
        return speakerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Speaker not found"));
    }

    public Speaker updateSpeaker(Long id, SpeakerRequest request) {
        Speaker existing = speakerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Speaker not found"));
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setPhone(request.getPhone());
        existing.setDesignation(request.getDesignation());
        existing.setBio(request.getBio());
        existing.setOrganization(request.getOrganization());
        existing.setExpertise(request.getExpertise());
        existing.setEvent(event);
        return speakerRepository.save(existing);
    }

    public void deleteSpeaker(Long id) {
        speakerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Speaker not found"));
        speakerRepository.deleteById(id);
    }
}
