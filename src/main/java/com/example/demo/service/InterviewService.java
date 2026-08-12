package com.example.demo.service;

import java.time.LocalDate;
import com.example.demo.dto.InterviewRequestDTO;
import com.example.demo.entity.Candidate;
import com.example.demo.entity.User;
import com.example.demo.repository.CandidateRepository;
import com.example.demo.repository.UserRepository;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Interview;
import com.example.demo.repository.InterviewRepository;

@Service
public class InterviewService {
	@Autowired
	private CandidateRepository candidateRepository;

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private EmailService emailService;

    @Autowired
    private InterviewRepository interviewRepository;

    // ===========================
    // CRUD Operations
    // ===========================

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

            interview.setCandidate(updatedInterview.getCandidate());
            interview.setInterviewer(updatedInterview.getInterviewer());
            interview.setInterviewDate(updatedInterview.getInterviewDate());
            interview.setInterviewTime(updatedInterview.getInterviewTime());
            interview.setMode(updatedInterview.getMode());
            interview.setRound(updatedInterview.getRound());
            interview.setStatus(updatedInterview.getStatus());

            return interviewRepository.save(interview);
        }

        return null;
    }
    
    public Interview scheduleInterview(InterviewRequestDTO dto) {

        Candidate candidate = candidateRepository
                .findById(dto.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidate Not Found"));

        User interviewer = userRepository
                .findById(dto.getInterviewerId())
                .orElseThrow(() -> new RuntimeException("Interviewer Not Found"));

        Interview interview = new Interview();

        interview.setCandidate(candidate);
        interview.setInterviewer(interviewer);

        interview.setInterviewDate(dto.getInterviewDate());
        interview.setInterviewTime(dto.getInterviewTime());

        interview.setMode(dto.getMode());
        interview.setRound(dto.getRound());
        interview.setStatus(dto.getStatus());

        Interview savedInterview = interviewRepository.save(interview);

     // Send Interview Email
     String subject = "Interview Scheduled";

     String body =
             "Dear " + candidate.getName() + ",\n\n" +
             "Your interview has been scheduled successfully.\n\n" +
             "Interview Details:\n" +
             "Date : " + interview.getInterviewDate() + "\n" +
             "Time : " + interview.getInterviewTime() + "\n" +
             "Mode : " + interview.getMode() + "\n" +
             "Round : " + interview.getRound() + "\n\n" +
             "Best of Luck!\n\n" +
             "Regards,\nHR Team";

     emailService.sendEmail(candidate.getEmail(), subject, body);

     return savedInterview;
    }
    // Delete Interview
    public void deleteInterview(Long id) {
        interviewRepository.deleteById(id);
    }

    // ===========================
    // Business Methods
    // ===========================

    // Today's Interviews
    public List<Interview> getTodayInterviews() {
        return interviewRepository.findByInterviewDate(LocalDate.now());
    }

    // Upcoming Interviews
    public List<Interview> getUpcomingInterviews() {
        return interviewRepository.findByInterviewDateGreaterThan(LocalDate.now());
    }

    // Interviews By Status
    public List<Interview> getInterviewsByStatus(String status) {
        return interviewRepository.findByStatus(status);
    }

    // Today's Interview Count
    public long getTodayInterviewCount() {
        return interviewRepository.countByInterviewDate(LocalDate.now());
    }

}