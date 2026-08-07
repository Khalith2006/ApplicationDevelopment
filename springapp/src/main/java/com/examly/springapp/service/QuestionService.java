package com.examly.springapp.service;

import com.examly.springapp.dto.QuestionRequest;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Question;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.Role;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.QuestionRepository;
import com.examly.springapp.repository.EventRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EventRepository eventRepository;

    public Question askQuestion(Long userId, Long eventId, QuestionRequest request) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        if (user.getRole() == Role.ADMIN) {
            throw new AccessDeniedException("ADMIN cannot ask questions");
        }
        Question question = new Question();
        question.setQuestion(request.getQuestion());
        question.setParticipant(user);
        question.setEvent(event);
        return questionRepository.save(question);
    }

    public Question answerQuestion(Long questionId, String answer) {
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
        question.setAnswer(answer);
        return questionRepository.save(question);
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public Question getQuestionById(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
    }

    public String deleteQuestion(Long id) {
        questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found"));
        questionRepository.deleteById(id);
        return "Question Deleted Successfully";
    }

    public List<Question> getQuestionsByEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));
        return questionRepository.findByEvent(event);
    }

    public List<Question> getQuestionsByParticipant(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return questionRepository.findByParticipant(user);
    }

}
