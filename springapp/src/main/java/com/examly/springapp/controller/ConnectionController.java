package com.examly.springapp.controller;

import com.examly.springapp.model.Connection;
import com.examly.springapp.service.ConnectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/connections")
@CrossOrigin("*")
public class ConnectionController {

    @Autowired
    private ConnectionService connectionService;

    @PostMapping("/send")
    public Connection sendConnection(@RequestParam Long senderId,
                                     @RequestParam Long receiverId) {
        return connectionService.sendConnection(senderId, receiverId);
    }

    @PutMapping("/{id}/status")
    public Connection updateStatus(@PathVariable Long id,
                                   @RequestParam String status) {
        return connectionService.updateStatus(id, status);
    }

    @GetMapping("/user/{userId}")
    public List<Connection> getConnectionsByUser(@PathVariable Long userId) {
        return connectionService.getConnectionsByUser(userId);
    }

    @GetMapping
    public List<Connection> getAllConnections() {
        return connectionService.getAllConnections();
    }

    @GetMapping("/{id}")
    public Connection getConnectionById(@PathVariable Long id) {
        return connectionService.getConnectionById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteConnection(@PathVariable Long id) {
        connectionService.deleteConnection(id);
        return "Connection deleted successfully";
    }
}
