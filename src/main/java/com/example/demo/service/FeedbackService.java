package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Feedback;
import com.example.demo.repository.FeedbackRepository;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public Feedback saveFeedback(Feedback feedback) {
        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbackRepository.findAll();
    }

    public Feedback getFeedbackById(Long id) {
        return feedbackRepository.findById(id).orElse(null);
    }

    public Feedback updateFeedback(Long id, Feedback updatedFeedback) {

        Feedback feedback =
                feedbackRepository.findById(id).orElse(null);

        if (feedback != null) {

            feedback.setCandidateName(updatedFeedback.getCandidateName());
            feedback.setInterviewerName(updatedFeedback.getInterviewerName());
            feedback.setTechnicalRating(updatedFeedback.getTechnicalRating());
            feedback.setCommunicationRating(updatedFeedback.getCommunicationRating());
            feedback.setProblemSolvingRating(updatedFeedback.getProblemSolvingRating());
            feedback.setOverallFeedback(updatedFeedback.getOverallFeedback());
            feedback.setResult(updatedFeedback.getResult());

            return feedbackRepository.save(feedback);
        }

        return null;
    }

    public void deleteFeedback(Long id) {
        feedbackRepository.deleteById(id);
    }
}