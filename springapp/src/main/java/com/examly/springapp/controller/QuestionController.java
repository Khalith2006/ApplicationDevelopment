package com.examly.springapp.controller;

import com.examly.springapp.dto.QuestionRequest;
import com.examly.springapp.model.Question;
import com.examly.springapp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin("*")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping("/{userId}/{eventId}")
    public Question askQuestion(@PathVariable Long userId,
                                @PathVariable Long eventId,
                                @RequestBody QuestionRequest request) {
        return questionService.askQuestion(userId, eventId, request);
    }

    @PutMapping("/{questionId}/answer")
    public Question answerQuestion(@PathVariable Long questionId,
                                   @RequestParam String answer) {
        return questionService.answerQuestion(questionId, answer);
    }

    @GetMapping
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    @GetMapping("/{id}")
    public Question getQuestionById(@PathVariable Long id) {
        return questionService.getQuestionById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteQuestion(@PathVariable Long id) {
        return questionService.deleteQuestion(id);
    }

    @GetMapping("/event/{eventId}")
    public List<Question> getQuestionsByEvent(@PathVariable Long eventId) {
        return questionService.getQuestionsByEvent(eventId);
    }

    @GetMapping("/participant/{userId}")
    public List<Question> getQuestionsByParticipant(@PathVariable Long userId) {
        return questionService.getQuestionsByParticipant(userId);
    }
}