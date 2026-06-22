package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Candidate;
import com.example.demo.repository.CandidateRepository;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    // Save Candidate
    public Candidate saveCandidate(Candidate candidate) {
        return candidateRepository.save(candidate);
    }

    // Get All Candidates
    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    // Get Candidate By ID
    public Candidate getCandidateById(Long id) {
        return candidateRepository.findById(id).orElse(null);
    }

    // Update Candidate
    public Candidate updateCandidate(Long id, Candidate updatedCandidate) {

        Candidate existingCandidate =
                candidateRepository.findById(id).orElse(null);

        if (existingCandidate != null) {

            existingCandidate.setName(updatedCandidate.getName());
            existingCandidate.setEmail(updatedCandidate.getEmail());
            existingCandidate.setPhone(updatedCandidate.getPhone());
            existingCandidate.setCollege(updatedCandidate.getCollege());
            existingCandidate.setBranch(updatedCandidate.getBranch());
            existingCandidate.setCgpa(updatedCandidate.getCgpa());
            existingCandidate.setSkills(updatedCandidate.getSkills());
            existingCandidate.setResumeUrl(updatedCandidate.getResumeUrl());
            existingCandidate.setStatus(updatedCandidate.getStatus());

            return candidateRepository.save(existingCandidate);
        }

        return null;
    }

    // Delete Candidate
    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }
}