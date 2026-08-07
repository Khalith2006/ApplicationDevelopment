package com.examly.springapp.service;

import com.examly.springapp.dto.ChatRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Chat;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ChatRepository;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    public Chat sendMessage(Long userId, Long eventId, ChatRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        Chat chat = new Chat();
        chat.setMessage(request.getMessage());
        chat.setParticipant(user);
        chat.setEvent(event);
        chat.setSentAt(LocalDateTime.now());
        return chatRepository.save(chat);
    }

    public List<Chat> getAllChats() {
        return chatRepository.findAll();
    }

    public Chat getChatById(Long id) {
        return chatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chat not found"));
    }

    public String deleteChat(Long id) {
        chatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chat not found"));
        chatRepository.deleteById(id);
        return "Chat Deleted Successfully";
    }

    public List<Chat> getChatsByEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return chatRepository.findByEvent(event);
    }

    public List<Chat> getChatsByParticipant(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return chatRepository.findByParticipant(user);
    }

}
