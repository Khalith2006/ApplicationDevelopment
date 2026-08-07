package com.examly.springapp.repository;

import com.examly.springapp.model.Connection;
import com.examly.springapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ConnectionRepository extends JpaRepository<Connection, Long> {
    List<Connection> findBySender(User sender);
    List<Connection> findByReceiver(User receiver);
    List<Connection> findBySenderOrReceiver(User sender, User receiver);
}
