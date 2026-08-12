package com.example.demo.service;

import java.util.List;
import com.example.demo.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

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

        return candidateRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Candidate with id " + id + " not found"));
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
 // Search Candidate By Name
    public List<Candidate> searchByName(String name) {
        return candidateRepository.findByNameContainingIgnoreCase(name);
    }

    // Search Candidate By Email
    public List<Candidate> searchByEmail(String email) {
        return candidateRepository.findByEmailContainingIgnoreCase(email);
    }

    // Search Candidate By Skills
    public List<Candidate> searchBySkills(String skills) {
        return candidateRepository.findBySkillsContainingIgnoreCase(skills);
    }
 // Pagination
    public Page<Candidate> getCandidatesByPage(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return candidateRepository.findAll(pageable);
    }

    // Sort by Name
    public List<Candidate> sortByName() {

        return candidateRepository.findAll(
                Sort.by(Sort.Direction.ASC, "name"));
    }

    // Sort by CGPA
    public List<Candidate> sortByCgpa() {

        return candidateRepository.findAll(
                Sort.by(Sort.Direction.DESC, "cgpa"));
    }
}