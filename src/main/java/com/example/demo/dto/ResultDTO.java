package com.example.demo.dto;

public class ResultDTO {

    private Long candidateId;
    private Long interviewId;
    private String finalStatus;
    private String remarks;

    // Default Constructor
    public ResultDTO() {
    }

    // Parameterized Constructor
    public ResultDTO(Long candidateId,
                     Long interviewId,
                     String finalStatus,
                     String remarks) {

        this.candidateId = candidateId;
        this.interviewId = interviewId;
        this.finalStatus = finalStatus;
        this.remarks = remarks;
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

    public String getFinalStatus() {
        return finalStatus;
    }

    public void setFinalStatus(String finalStatus) {
        this.finalStatus = finalStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}