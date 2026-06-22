package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Interview;
import com.example.demo.repository.InterviewRepository;

@Service
public class InterviewService {

    @Autowired
    private InterviewRepository interviewRepository;

    // Save Interview
    public Interview saveInterview(Interview interview) {
        return interviewRepository.save(interview);
    }

    // Get All Interviews
    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    // Get Interview By ID
    public Interview getInterviewById(Long id) {
        return interviewRepository.findById(id).orElse(null);
    }

    // Update Interview
    public Interview updateInterview(Long id, Interview updatedInterview) {

        Interview interview = interviewRepository.findById(id).orElse(null);

        if (interview != null) {

            interview.setCandidateName(updatedInterview.getCandidateName());
            interview.setInterviewerName(updatedInterview.getInterviewerName());
            interview.setInterviewDate(updatedInterview.getInterviewDate());
            interview.setInterviewTime(updatedInterview.getInterviewTime());
            interview.setInterviewMode(updatedInterview.getInterviewMode());
            interview.setStatus(updatedInterview.getStatus());

            return interviewRepository.save(interview);
        }

        return null;
    }

    // Delete Interview
    public void deleteInterview(Long id) {
        interviewRepository.deleteById(id);
    }
}