package com.example.demo.dto;

public class FeedbackDTO {

    private Long id;
    private Long candidateId;
    private Long interviewId;
    private Long interviewerId;

    private String candidateName;
    private String interviewerName;
    private String technicalRating;
    private String communicationRating;
    private String problemSolvingRating;
    private String overallFeedback;
    private String result;

    public FeedbackDTO() {
    }

    public FeedbackDTO(Long id, String candidateName,
            String interviewerName,
            String technicalRating,
            String communicationRating,
            String problemSolvingRating,
            String overallFeedback,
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

    public Long getCandidateId() {
        return candidateId;
    }

    public void setCandidateId(Long candidateId) {
        this.candidateId = candidateId;
    }

    public Long getInterviewId() {
        return interviewId;
    }

    public void setInterviewId(Long interviewId) {
        this.interviewId = interviewId;
    }

    public Long getInterviewerId() {
        return interviewerId;
    }

    public void setInterviewerId(Long interviewerId) {
        this.interviewerId = interviewerId;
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