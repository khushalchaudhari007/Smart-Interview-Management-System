package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Candidate;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    long countByStatus(String status);

    List<Candidate> findByNameContainingIgnoreCase(String name);

    List<Candidate> findByEmailContainingIgnoreCase(String email);

    List<Candidate> findBySkillsContainingIgnoreCase(String skills);

}