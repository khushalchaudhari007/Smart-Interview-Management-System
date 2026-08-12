package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.Interview;
import com.example.demo.service.InterviewService;
import com.example.demo.dto.InterviewRequestDTO;
@RestController
@RequestMapping("/api/interviews")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    // Add Interview
    @PostMapping
    public Interview scheduleInterview(
            @RequestBody InterviewRequestDTO dto) {

        return interviewService.scheduleInterview(dto);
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

    // ===========================
    // Business APIs
    // ===========================

    // Today's Interviews
    @GetMapping("/today")
    public List<Interview> getTodayInterviews() {
        return interviewService.getTodayInterviews();
    }

    // Upcoming Interviews
    @GetMapping("/upcoming")
    public List<Interview> getUpcomingInterviews() {
        return interviewService.getUpcomingInterviews();
    }

    // Interviews By Status
    @GetMapping("/status/{status}")
    public List<Interview> getInterviewsByStatus(@PathVariable String status) {
        return interviewService.getInterviewsByStatus(status);
    }
}