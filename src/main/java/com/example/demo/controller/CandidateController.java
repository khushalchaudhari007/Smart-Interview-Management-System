package com.example.demo.controller;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Candidate;
import com.example.demo.service.CandidateService;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    // Add Candidate
    @PostMapping
    public Candidate saveCandidate(@RequestBody Candidate candidate) {
        return candidateService.saveCandidate(candidate);
    }

    // Get All Candidates
    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateService.getAllCandidates();
    }

    // Get Candidate By ID
    @GetMapping("/{id}")
    public Candidate getCandidateById(@PathVariable Long id) {
        return candidateService.getCandidateById(id);
    }

    // Update Candidate
    @PutMapping("/{id}")
    public Candidate updateCandidate(@PathVariable Long id,
                                     @RequestBody Candidate candidate) {

        return candidateService.updateCandidate(id, candidate);
    }

    // Delete Candidate
    @DeleteMapping("/{id}")
    public void deleteCandidate(@PathVariable Long id) {
        candidateService.deleteCandidate(id);
    }
 // Search Candidate By Name
    @GetMapping("/search/name/{name}")
    public List<Candidate> searchByName(@PathVariable String name) {
        return candidateService.searchByName(name);
    }

    // Search Candidate By Email
    @GetMapping("/search/email/{email}")
    public List<Candidate> searchByEmail(@PathVariable String email) {
        return candidateService.searchByEmail(email);
    }

    // Search Candidate By Skills
    @GetMapping("/search/skills/{skills}")
    public List<Candidate> searchBySkills(@PathVariable String skills) {
        return candidateService.searchBySkills(skills);
    }
 // Pagination
    @GetMapping("/page")
    public Page<Candidate> getCandidatesByPage(
            @RequestParam int page,
            @RequestParam int size) {

        return candidateService.getCandidatesByPage(page, size);
    }

    // Sort by Name
    @GetMapping("/sort/name")
    public List<Candidate> sortByName() {

        return candidateService.sortByName();
    }

    // Sort by CGPA
    @GetMapping("/sort/cgpa")
    public List<Candidate> sortByCgpa() {

        return candidateService.sortByCgpa();
    }
} 