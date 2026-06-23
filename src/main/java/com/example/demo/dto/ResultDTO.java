package com.example.demo.dto;

public class ResultDTO {

    private Long id;
    private String candidateName;
    private String interviewRound;
    private String resultStatus;
    private String remarks;

    public ResultDTO() {
    }

    public ResultDTO(Long id, String candidateName,
            String interviewRound,
            String resultStatus,
            String remarks) {

        this.id = id;
        this.candidateName = candidateName;
        this.interviewRound = interviewRound;
        this.resultStatus = resultStatus;
        this.remarks = remarks;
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

    public String getInterviewRound() {
        return interviewRound;
    }

    public void setInterviewRound(String interviewRound) {
        this.interviewRound = interviewRound;
    }

    public String getResultStatus() {
        return resultStatus;
    }

    public void setResultStatus(String resultStatus) {
        this.resultStatus = resultStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}