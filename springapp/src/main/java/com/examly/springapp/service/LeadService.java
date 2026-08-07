package com.examly.springapp.service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.ExhibitionBooth;
import com.examly.springapp.model.Lead;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ExhibitionBoothRepository;
import com.examly.springapp.repository.LeadRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeadService {

    @Autowired
    private LeadRepository leadRepository;

    @Autowired
    private ExhibitionBoothRepository boothRepository;

    @Autowired
    private UserRepository userRepository;

    public Lead captureLead(Long capturedByUserId, Long boothId, Long visitorId, String notes) {
        User capturedBy = userRepository.findById(capturedByUserId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (capturedBy.getRole() != Role.ORGANIZER && capturedBy.getRole() != Role.SPONSOR && capturedBy.getRole() != Role.ADMIN)
            throw new AccessDeniedException("Only ORGANIZER, SPONSOR, or ADMIN can capture leads");
        ExhibitionBooth booth = boothRepository.findById(boothId)
                .orElseThrow(() -> new ResourceNotFoundException("Exhibition booth not found"));
        User visitor = userRepository.findById(visitorId)
                .orElseThrow(() -> new ResourceNotFoundException("Visitor not found"));
        Lead lead = new Lead();
        lead.setBooth(booth);
        lead.setVisitor(visitor);
        lead.setNotes(notes);
        return leadRepository.save(lead);
    }

    public List<Lead> getLeadsByBooth(Long boothId) {
        ExhibitionBooth booth = boothRepository.findById(boothId)
                .orElseThrow(() -> new ResourceNotFoundException("Exhibition booth not found"));
        return leadRepository.findByBooth(booth);
    }

    public List<Lead> getAllLeads() {
        return leadRepository.findAll();
    }

    public Lead getLeadById(Long id) {
        return leadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead not found"));
    }

    public void deleteLead(Long id) {
        leadRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lead not found"));
        leadRepository.deleteById(id);
    }
}
