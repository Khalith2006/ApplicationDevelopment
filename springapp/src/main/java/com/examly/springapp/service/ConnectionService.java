package com.examly.springapp.service;

import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.Connection;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.ConnectionRepository;
import com.examly.springapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConnectionService {

    @Autowired
    private ConnectionRepository connectionRepository;

    @Autowired
    private UserRepository userRepository;

    public Connection sendConnection(Long senderId, Long receiverId) {
        User sender = userRepository.findById(senderId)
                .orElseThrow(() -> new ResourceNotFoundException("Sender not found"));
        User receiver = userRepository.findById(receiverId)
                .orElseThrow(() -> new ResourceNotFoundException("Receiver not found"));
        Connection connection = new Connection();
        connection.setSender(sender);
        connection.setReceiver(receiver);
        return connectionRepository.save(connection);
    }

    public Connection updateStatus(Long connectionId, String status) {
        Connection existing = connectionRepository.findById(connectionId)
                .orElseThrow(() -> new ResourceNotFoundException("Connection not found"));
        existing.setStatus(status);
        return connectionRepository.save(existing);
    }

    public List<Connection> getConnectionsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return connectionRepository.findBySenderOrReceiver(user, user);
    }

    public List<Connection> getAllConnections() {
        return connectionRepository.findAll();
    }

    public Connection getConnectionById(Long id) {
        return connectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Connection not found"));
    }

    public void deleteConnection(Long id) {
        connectionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Connection not found"));
        connectionRepository.deleteById(id);
    }
}
