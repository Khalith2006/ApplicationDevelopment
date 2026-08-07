package com.examly.springapp.controller;

import com.examly.springapp.dto.ChatRequest;
import com.examly.springapp.model.Chat;
import com.examly.springapp.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chats")
@CrossOrigin("*")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @PostMapping("/{userId}/{eventId}")
    public Chat sendMessage(@PathVariable Long userId,
                            @PathVariable Long eventId,
                            @RequestBody ChatRequest request) {
        return chatService.sendMessage(userId, eventId, request);
    }

    @GetMapping
    public List<Chat> getAllChats() {
        return chatService.getAllChats();
    }

    @GetMapping("/{id}")
    public Chat getChatById(@PathVariable Long id) {
        return chatService.getChatById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteChat(@PathVariable Long id) {
        return chatService.deleteChat(id);
    }

    @GetMapping("/event/{eventId}")
    public List<Chat> getChatsByEvent(@PathVariable Long eventId) {
        return chatService.getChatsByEvent(eventId);
    }

    @GetMapping("/participant/{userId}")
    public List<Chat> getChatsByParticipant(@PathVariable Long userId) {
        return chatService.getChatsByParticipant(userId);
    }
}