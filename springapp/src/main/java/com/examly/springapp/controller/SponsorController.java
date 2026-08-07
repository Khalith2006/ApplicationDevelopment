package com.examly.springapp.controller;

import com.examly.springapp.dto.SponsorRequest;
import com.examly.springapp.model.Sponsor;
import com.examly.springapp.service.SponsorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sponsors")
@CrossOrigin("*")
public class SponsorController {

    @Autowired
    private SponsorService sponsorService;

    @PostMapping
    public Sponsor saveSponsor(@RequestBody SponsorRequest request) {
        return sponsorService.saveSponsor(request);
    }

    @GetMapping
    public List<Sponsor> getAllSponsors() {
        return sponsorService.getAllSponsors();
    }

    @GetMapping("/{id}")
    public Sponsor getSponsorById(@PathVariable Long id) {
        return sponsorService.getSponsorById(id);
    }

    @PutMapping("/{id}")
    public Sponsor updateSponsor(@PathVariable Long id, @RequestBody SponsorRequest request) {
        return sponsorService.updateSponsor(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteSponsor(@PathVariable Long id) {
        sponsorService.deleteSponsor(id);
        return "Sponsor deleted successfully";
    }
}
