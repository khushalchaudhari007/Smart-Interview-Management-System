package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.FeedbackDTO;
import com.example.demo.entity.Candidate;
import com.example.demo.entity.Feedback;
import com.example.demo.entity.Interview;
import com.example.demo.entity.User;
import com.example.demo.repository.CandidateRepository;
import com.example.demo.repository.FeedbackRepository;
import com.example.demo.repository.InterviewRepository;
import com.example.demo.repository.UserRepository;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private InterviewRepository interviewRepository;

    @Autowired
    private UserRepository userRepository;

    // Add Feedback
    public Feedback addFeedback(FeedbackDTO dto) {

        Candidate candidate = candidateRepository.findById(dto.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidate Not Found"));

        Interview interview = interviewRepository.findById(dto.getInterviewId())
                .orElseThrow(() -> new RuntimeException("Interview Not Found"));

        User interviewer = userRepository.findById(dto.getInterviewerId())
                .orElseThrow(() -> new RuntimeException("Interviewer Not Found"));

        Feedback feedback = new Feedback();

        feedback.setCandidate(candidate);
        feedback.setInterview(interview);
        feedback.setInterviewer(interviewer);

        feedback.setTechnicalRating(dto.getTechnicalRating());
        feedback.setCommunicationRating(dto.getCommunicationRating());
        feedback.setProblemSolvingRating(dto.getProblemSolvingRating());
        feedback.setOverallFeedback(dto.getOverallFeedback());
        feedback.setResult(dto.getResult());

        return feedbackRepository.save(feedback);
    }

    // Get All Feedback
    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    // Get Feedback By Id
    public Feedback getFeedbackById(Long id) {

        return feedbackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback Not Found"));
    }

    // Get Feedback By Candidate
    public List<Feedback> getFeedbackByCandidate(Long candidateId) {

        return feedbackRepository.findByCandidateId(candidateId);
    }

    // Get Feedback By Interview
    public List<Feedback> getFeedbackByInterview(Long interviewId) {

        return feedbackRepository.findByInterviewId(interviewId);
    }

    // Get Feedback By Interviewer
    public List<Feedback> getFeedbackByInterviewer(Long interviewerId) {

        return feedbackRepository.findByInterviewerId(interviewerId);
    }

    // Delete Feedback
    public void deleteFeedback(Long id) {

        feedbackRepository.deleteById(id);
    }
}