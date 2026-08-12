package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Feedback;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback, Long> {

    List<Feedback> findByCandidateId(Long candidateId);

    List<Feedback> findByInterviewId(Long interviewId);

    List<Feedback> findByInterviewerId(Long interviewerId);

}