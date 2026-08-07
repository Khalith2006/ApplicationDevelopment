package com.examly.springapp.controller;

import com.examly.springapp.dto.SpeakerRequest;
import com.examly.springapp.model.Speaker;
import com.examly.springapp.service.SpeakerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/speakers")
@CrossOrigin("*")
public class SpeakerController {

    @Autowired
    private SpeakerService speakerService;

    @PostMapping
    public Speaker saveSpeaker(@RequestBody SpeakerRequest request) {
        return speakerService.saveSpeaker(request);
    }

    @GetMapping
    public List<Speaker> getAllSpeakers() {
        return speakerService.getAllSpeakers();
    }

    @GetMapping("/{id}")
    public Speaker getSpeakerById(@PathVariable Long id) {
        return speakerService.getSpeakerById(id);
    }

    @PutMapping("/{id}")
    public Speaker updateSpeaker(@PathVariable Long id, @RequestBody SpeakerRequest request) {
        return speakerService.updateSpeaker(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteSpeaker(@PathVariable Long id) {
        speakerService.deleteSpeaker(id);
        return "Speaker deleted successfully";
    }
}
