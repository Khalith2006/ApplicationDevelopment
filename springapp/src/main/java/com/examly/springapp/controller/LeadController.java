package com.examly.springapp.controller;

import com.examly.springapp.model.Lead;
import com.examly.springapp.service.LeadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leads")
@CrossOrigin("*")
public class LeadController {

    @Autowired
    private LeadService leadService;

    @PostMapping("/capture/{capturedByUserId}")
    public Lead captureLead(@PathVariable Long capturedByUserId,
                            @RequestParam Long boothId,
                            @RequestParam Long visitorId,
                            @RequestParam(required = false) String notes) {
        return leadService.captureLead(capturedByUserId, boothId, visitorId, notes);
    }

    @GetMapping("/booth/{boothId}")
    public List<Lead> getLeadsByBooth(@PathVariable Long boothId) {
        return leadService.getLeadsByBooth(boothId);
    }

    @GetMapping
    public List<Lead> getAllLeads() {
        return leadService.getAllLeads();
    }

    @GetMapping("/{id}")
    public Lead getLeadById(@PathVariable Long id) {
        return leadService.getLeadById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteLead(@PathVariable Long id) {
        leadService.deleteLead(id);
        return "Lead deleted successfully";
    }
}
