package com.examly.springapp.controller;

import com.examly.springapp.dto.ExhibitionBoothRequest;
import com.examly.springapp.model.ExhibitionBooth;
import com.examly.springapp.service.ExhibitionBoothService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/booths")
@CrossOrigin("*")
public class ExhibitionBoothController {

    @Autowired
    private ExhibitionBoothService exhibitionBoothService;

    @PostMapping("/{userId}")
    public ExhibitionBooth saveExhibitionBooth(@PathVariable Long userId,
                                               @RequestBody ExhibitionBoothRequest request) {
        return exhibitionBoothService.saveExhibitionBooth(userId, request);
    }

    @GetMapping
    public List<ExhibitionBooth> getAllExhibitionBooths() {
        return exhibitionBoothService.getAllExhibitionBooths();
    }

    @GetMapping("/{id}")
    public ExhibitionBooth getExhibitionBoothById(@PathVariable Long id) {
        return exhibitionBoothService.getExhibitionBoothById(id);
    }

    @PutMapping("/{id}")
    public ExhibitionBooth updateExhibitionBooth(@PathVariable Long id,
                                                 @RequestBody ExhibitionBoothRequest request) {
        return exhibitionBoothService.updateExhibitionBooth(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteExhibitionBooth(@PathVariable Long id) {
        exhibitionBoothService.deleteExhibitionBooth(id);
        return "Exhibition Booth deleted successfully";
    }
}
