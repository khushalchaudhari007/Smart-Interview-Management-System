package com.example.demo.service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.DashboardDTO;
import com.example.demo.repository.CandidateRepository;
import com.example.demo.repository.InterviewRepository;
import com.example.demo.repository.UserRepository;

@Service
public class DashboardService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private InterviewRepository interviewRepository;

    public DashboardDTO getDashboardData() {

        DashboardDTO dashboard = new DashboardDTO();

        dashboard.setTotalUsers(userRepository.count());

        dashboard.setTotalCandidates(candidateRepository.count());

        dashboard.setTotalInterviews(interviewRepository.count());

        dashboard.setSelectedCandidates(
                candidateRepository.countByStatus("Selected"));

        dashboard.setRejectedCandidates(
                candidateRepository.countByStatus("Rejected"));

        dashboard.setPendingCandidates(
                candidateRepository.countByStatus("Pending"));

        dashboard.setTodayInterviews(
                interviewRepository.countByInterviewDate(LocalDate.now()));

        dashboard.setUpcomingInterviews(
                interviewRepository.countByInterviewDateAfter(LocalDate.now()));

        return dashboard;
    }
}