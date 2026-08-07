package com.examly.springapp.repository;

import com.examly.springapp.model.LiveSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LiveSessionRepository extends JpaRepository<LiveSession, Long> {
}