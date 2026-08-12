package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;

@Entity
@Table(name = "feedbacks")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Candidate
    @ManyToOne
    @JoinColumn(name = "candidate_id")
    @JsonBackReference("candidate-feedbacks")
    private Candidate candidate;

    // Interview
    @ManyToOne
    @JoinColumn(name = "interview_id")
    private Interview interview;

    // Interviewer
    @ManyToOne
    @JoinColumn(name = "interviewer_id")
    private User interviewer;

    // Ratings
    private String technicalRating;
    private String communicationRating;
    private String problemSolvingRating;
    private String overallFeedback;
    private String result;

    // Default Constructor
    public Feedback() {
    }

    // Parameterized Constructor
    public Feedback(Long id,
                    Candidate candidate,
                    Interview interview,
                    User interviewer,
                    String technicalRating,
                    String communicationRating,
                    String problemSolvingRating,
                    String overallFeedback,
                    String result) {

        this.id = id;
        this.candidate = candidate;
        this.interview = interview;
        this.interviewer = interviewer;
        this.technicalRating = technicalRating;
        this.communicationRating = communicationRating;
        this.problemSolvingRating = problemSolvingRating;
        this.overallFeedback = overallFeedback;
        this.result = result;
    }

    // ===========================
    // Getters & Setters
    // ===========================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Candidate getCandidate() {
        return candidate;
    }

    public void setCandidate(Candidate candidate) {
        this.candidate = candidate;
    }

    public Interview getInterview() {
        return interview;
    }

    public void setInterview(Interview interview) {
        this.interview = interview;
    }

    public User getInterviewer() {
        return interviewer;
    }

    public void setInterviewer(User interviewer) {
        this.interviewer = interviewer;
    }

    public String getTechnicalRating() {
        return technicalRating;
    }

    public void setTechnicalRating(String technicalRating) {
        this.technicalRating = technicalRating;
    }

    public String getCommunicationRating() {
        return communicationRating;
    }

    public void setCommunicationRating(String communicationRating) {
        this.communicationRating = communicationRating;
    }

    public String getProblemSolvingRating() {
        return problemSolvingRating;
    }

    public void setProblemSolvingRating(String problemSolvingRating) {
        this.problemSolvingRating = problemSolvingRating;
    }

    public String getOverallFeedback() {
        return overallFeedback;
    }

    public void setOverallFeedback(String overallFeedback) {
        this.overallFeedback = overallFeedback;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}