package com.examly.springapp.repository;

import com.examly.springapp.model.Event;
import com.examly.springapp.model.Registration;
import com.examly.springapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {

    List<Registration> findByParticipant(User participant);

    List<Registration> findByEvent(Event event);

    Optional<Registration> findByParticipantAndEvent(User participant, Event event);

}