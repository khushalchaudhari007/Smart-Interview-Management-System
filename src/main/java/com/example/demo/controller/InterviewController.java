package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Interview;
import com.example.demo.service.InterviewService;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    // Add Interview
    @PostMapping
    public Interview saveInterview(@RequestBody Interview interview) {
        return interviewService.saveInterview(interview);
    }

    // Get All Interviews
    @GetMapping
    public List<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    // Get Interview By ID
    @GetMapping("/{id}")
    public Interview getInterviewById(@PathVariable Long id) {
        return interviewService.getInterviewById(id);
    }

    // Update Interview
    @PutMapping("/{id}")
    public Interview updateInterview(@PathVariable Long id,
                                     @RequestBody Interview interview) {

        return interviewService.updateInterview(id, interview);
    }

    // Delete Interview
    @DeleteMapping("/{id}")
    public void deleteInterview(@PathVariable Long id) {
        interviewService.deleteInterview(id);
    }
}