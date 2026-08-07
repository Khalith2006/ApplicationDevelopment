package com.examly.springapp.service;

import com.examly.springapp.dto.SponsorRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.Sponsor;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.SponsorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SponsorService {

    @Autowired
    private SponsorRepository sponsorRepository;

    @Autowired
    private EventRepository eventRepository;

    public Sponsor saveSponsor(SponsorRequest request) {
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        Sponsor sponsor = new Sponsor();
        sponsor.setSponsorName(request.getSponsorName());
        sponsor.setCompanyName(request.getCompanyName());
        sponsor.setEmail(request.getEmail());
        sponsor.setPhone(request.getPhone());
        sponsor.setSponsorshipAmount(request.getSponsorshipAmount());
        sponsor.setEvent(event);
        return sponsorRepository.save(sponsor);
    }

    public List<Sponsor> getAllSponsors() {
        return sponsorRepository.findAll();
    }

    public Sponsor getSponsorById(Long id) {
        return sponsorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sponsor not found"));
    }

    public Sponsor updateSponsor(Long id, SponsorRequest request) {
        Sponsor existing = sponsorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sponsor not found"));
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        existing.setSponsorName(request.getSponsorName());
        existing.setCompanyName(request.getCompanyName());
        existing.setEmail(request.getEmail());
        existing.setPhone(request.getPhone());
        existing.setSponsorshipAmount(request.getSponsorshipAmount());
        existing.setEvent(event);
        return sponsorRepository.save(existing);
    }

    public void deleteSponsor(Long id) {
        sponsorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sponsor not found"));
        sponsorRepository.deleteById(id);
    }
}
