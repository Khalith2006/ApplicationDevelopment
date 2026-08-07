package com.examly.springapp.repository;

import com.examly.springapp.model.Poll;
import com.examly.springapp.model.PollVote;
import com.examly.springapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PollVoteRepository extends JpaRepository<PollVote, Long> {
    List<PollVote> findByPoll(Poll poll);
    boolean existsByPollAndUser(Poll poll, User user);
}
