package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.FeedbackDTO;
import com.example.demo.entity.Feedback;
import com.example.demo.service.FeedbackService;

@RestController
@RequestMapping("/api/feedbacks")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public Feedback addFeedback(@RequestBody FeedbackDTO dto) {
        return feedbackService.addFeedback(dto);
    }

    @GetMapping
    public List<Feedback> getAllFeedback() {
        return feedbackService.getAllFeedback();
    }

    @GetMapping("/{id}")
    public Feedback getFeedbackById(@PathVariable Long id) {
        return feedbackService.getFeedbackById(id);
    }

    @GetMapping("/candidate/{candidateId}")
    public List<Feedback> getByCandidate(@PathVariable Long candidateId) {
        return feedbackService.getFeedbackByCandidate(candidateId);
    }

    @GetMapping("/interview/{interviewId}")
    public List<Feedback> getByInterview(@PathVariable Long interviewId) {
        return feedbackService.getFeedbackByInterview(interviewId);
    }

    @GetMapping("/interviewer/{interviewerId}")
    public List<Feedback> getByInterviewer(@PathVariable Long interviewerId) {
        return feedbackService.getFeedbackByInterviewer(interviewerId);
    }

    @DeleteMapping("/{id}")
    public void deleteFeedback(@PathVariable Long id) {
        feedbackService.deleteFeedback(id);
    }
}