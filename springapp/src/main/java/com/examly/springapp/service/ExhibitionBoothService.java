package com.examly.springapp.service;

import com.examly.springapp.dto.ExhibitionBoothRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.ExhibitionBooth;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.ExhibitionBoothRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExhibitionBoothService {

    @Autowired
    private ExhibitionBoothRepository exhibitionBoothRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    public ExhibitionBooth saveExhibitionBooth(Long userId, ExhibitionBoothRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        if (user.getRole() != Role.ORGANIZER && user.getRole() != Role.SPONSOR && user.getRole() != Role.ADMIN)
            throw new AccessDeniedException("Only ORGANIZER, SPONSOR, or ADMIN can create booths");
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        ExhibitionBooth booth = new ExhibitionBooth();
        booth.setBoothName(request.getBoothName());
        booth.setCompanyName(request.getCompanyName());
        booth.setDescription(request.getDescription());
        booth.setLocation(request.getLocation());
        booth.setEvent(event);
        return exhibitionBoothRepository.save(booth);
    }

    public List<ExhibitionBooth> getAllExhibitionBooths() {
        return exhibitionBoothRepository.findAll();
    }

    public ExhibitionBooth getExhibitionBoothById(Long id) {
        return exhibitionBoothRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exhibition booth not found"));
    }

    public ExhibitionBooth updateExhibitionBooth(Long id, ExhibitionBoothRequest request) {
        ExhibitionBooth existing = exhibitionBoothRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exhibition booth not found"));
        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        existing.setBoothName(request.getBoothName());
        existing.setCompanyName(request.getCompanyName());
        existing.setDescription(request.getDescription());
        existing.setLocation(request.getLocation());
        existing.setEvent(event);
        return exhibitionBoothRepository.save(existing);
    }

    public void deleteExhibitionBooth(Long id) {
        exhibitionBoothRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Exhibition booth not found"));
        exhibitionBoothRepository.deleteById(id);
    }
}
