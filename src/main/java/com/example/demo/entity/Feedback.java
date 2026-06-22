package com.example.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "feedbacks")
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String candidateName;
    private String interviewerName;
    private String technicalRating;
    private String communicationRating;
    private String problemSolvingRating;
    private String overallFeedback;
    private String result;

    public Feedback() {
    }

    public Feedback(Long id, String candidateName, String interviewerName,
                    String technicalRating, String communicationRating,
                    String problemSolvingRating, String overallFeedback,
                    String result) {

        this.id = id;
        this.candidateName = candidateName;
        this.interviewerName = interviewerName;
        this.technicalRating = technicalRating;
        this.communicationRating = communicationRating;
        this.problemSolvingRating = problemSolvingRating;
        this.overallFeedback = overallFeedback;
        this.result = result;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCandidateName() {
        return candidateName;
    }

    public void setCandidateName(String candidateName) {
        this.candidateName = candidateName;
    }

    public String getInterviewerName() {
        return interviewerName;
    }

    public void setInterviewerName(String interviewerName) {
        this.interviewerName = interviewerName;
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