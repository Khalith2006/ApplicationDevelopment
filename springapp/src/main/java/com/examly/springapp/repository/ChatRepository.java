package com.examly.springapp.repository;

import com.examly.springapp.model.Chat;
import com.examly.springapp.model.Event;
import com.examly.springapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatRepository extends JpaRepository<Chat, Long> {

    List<Chat> findByEvent(Event event);

    List<Chat> findByParticipant(User participant);

    List<Chat> findByEventAndParticipant(Event event, User participant);

}