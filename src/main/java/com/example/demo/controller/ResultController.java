package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.ResultDTO;
import com.example.demo.entity.Result;
import com.example.demo.service.ResultService;

@RestController
@RequestMapping("/api/results")
public class ResultController {

    @Autowired
    private ResultService resultService;

    // ==========================
    // Publish Result
    // ==========================
    @PostMapping
    public Result generateResult(@RequestBody ResultDTO dto) {

        return resultService.generateResult(dto);
    }

    // ==========================
    // Get All Results
    // ==========================
    @GetMapping
    public List<Result> getAllResults() {

        return resultService.getAllResults();
    }

    // ==========================
    // Get Result By Id
    // ==========================
    @GetMapping("/{id}")
    public Result getResultById(@PathVariable Long id) {

        return resultService.getResultById(id);
    }

    // ==========================
    // Get Result By Candidate
    // ==========================
    @GetMapping("/candidate/{candidateId}")
    public List<Result> getResultByCandidate(@PathVariable Long candidateId) {

        return resultService.getResultByCandidate(candidateId);
    }

    // ==========================
    // Get Result By Interview
    // ==========================
    @GetMapping("/interview/{interviewId}")
    public List<Result> getResultByInterview(@PathVariable Long interviewId) {

        return resultService.getResultByInterview(interviewId);
    }

    // ==========================
    // Update Result
    // ==========================
    @PutMapping("/{id}")
    public Result updateResult(@PathVariable Long id,
                               @RequestBody ResultDTO dto) {

        return resultService.updateResult(id, dto);
    }

    // ==========================
    // Delete Result
    // ==========================
    @DeleteMapping("/{id}")
    public String deleteResult(@PathVariable Long id) {

        resultService.deleteResult(id);

        return "Result Deleted Successfully";
    }
}