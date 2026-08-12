package com.example.demo.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Interview;

public interface InterviewRepository extends JpaRepository<Interview, Long> {

    // Today's Interviews
    List<Interview> findByInterviewDate(LocalDate interviewDate);

    // Upcoming Interviews
    List<Interview> findByInterviewDateGreaterThan(LocalDate interviewDate);

    // Interviews By Status
    List<Interview> findByStatus(String status);

    // Today's Interview Count
    long countByInterviewDate(LocalDate interviewDate);

    long countByInterviewDateAfter(LocalDate interviewDate);
}