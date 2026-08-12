package com.example.demo.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ResultDTO;
import com.example.demo.entity.Candidate;
import com.example.demo.entity.Interview;
import com.example.demo.entity.Result;
import com.example.demo.repository.CandidateRepository;
import com.example.demo.repository.InterviewRepository;
import com.example.demo.repository.ResultRepository;

@Service
public class ResultService {

    @Autowired
    private ResultRepository resultRepository;

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private EmailService emailService;
    
    @Autowired
    private InterviewRepository interviewRepository;

    // ==========================
    // Publish Result
    // ==========================
    public Result generateResult(ResultDTO dto) {

        // Find Candidate
        Candidate candidate = candidateRepository.findById(dto.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidate Not Found"));

        // Find Interview
        Interview interview = interviewRepository.findById(dto.getInterviewId())
                .orElseThrow(() -> new RuntimeException("Interview Not Found"));

        // Create Result
        Result result = new Result();

        result.setCandidate(candidate);
        result.setInterview(interview);

        String status = dto.getFinalStatus().trim();

        result.setFinalStatus(status);
        result.setRemarks(dto.getRemarks());
        result.setGeneratedDate(LocalDate.now());

        // Update Candidate Status Automatically
        candidate.setStatus(status);
        candidateRepository.save(candidate);

        // Save Result
        Result savedResult = resultRepository.save(result);

        String subject = "Interview Result";

        String body;

        if (status.equalsIgnoreCase("Selected")) {

            body =
                    "Dear " + candidate.getName() + ",\n\n" +
                    "Congratulations!\n\n" +
                    "You have been SELECTED.\n\n" +
                    "Remarks : " + dto.getRemarks() + "\n\n" +
                    "HR Team";

        } else {

            body =
                    "Dear " + candidate.getName() + ",\n\n" +
                    "Thank you for attending the interview.\n\n" +
                    "Result : " + status + "\n" +
                    "Remarks : " + dto.getRemarks() + "\n\n" +
                    "We wish you success in your future career.\n\n" +
                    "HR Team";
        }

        emailService.sendEmail(candidate.getEmail(), subject, body);

        return savedResult;
        }

    // ==========================
    // Get All Results
    // ==========================
    public List<Result> getAllResults() {

        return resultRepository.findAll();
    }

    // ==========================
    // Get Result By Id
    // ==========================
    public Result getResultById(Long id) {

        return resultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Result Not Found"));
    }

    // ==========================
    // Get Result By Candidate
    // ==========================
    public List<Result> getResultByCandidate(Long candidateId) {

        return resultRepository.findByCandidateId(candidateId);
    }

    // ==========================
    // Get Result By Interview
    // ==========================
    public List<Result> getResultByInterview(Long interviewId) {

        return resultRepository.findByInterviewId(interviewId);
    }

    // ==========================
    // Update Result
    // ==========================
    public Result updateResult(Long id, ResultDTO dto) {

        Result result = resultRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Result Not Found"));

        Candidate candidate = candidateRepository.findById(dto.getCandidateId())
                .orElseThrow(() -> new RuntimeException("Candidate Not Found"));

        Interview interview = interviewRepository.findById(dto.getInterviewId())
                .orElseThrow(() -> new RuntimeException("Interview Not Found"));

        String status = dto.getFinalStatus().trim();

        result.setCandidate(candidate);
        result.setInterview(interview);
        result.setFinalStatus(status);
        result.setRemarks(dto.getRemarks());

        // Update Candidate Status
        candidate.setStatus(status);
        candidateRepository.save(candidate);

        return resultRepository.save(result);
    }

    // ==========================
    // Delete Result
    // ==========================
    public void deleteResult(Long id) {

        if (!resultRepository.existsById(id)) {
            throw new RuntimeException("Result Not Found");
        }

        resultRepository.deleteById(id);
    }
}