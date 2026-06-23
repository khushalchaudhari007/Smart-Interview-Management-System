package com.example.demo.dto;

public class InterviewDTO {

    private Long id;
    private String candidateName;
    private String interviewerName;
    private String interviewDate;
    private String interviewType;

    public InterviewDTO() {
    }

    public InterviewDTO(Long id, String candidateName,
                        String interviewerName,
                        String interviewDate,
                        String interviewType) {
        this.id = id;
        this.candidateName = candidateName;
        this.interviewerName = interviewerName;
        this.interviewDate = interviewDate;
        this.interviewType = interviewType;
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

    public String getInterviewDate() {
        return interviewDate;
    }

    public void setInterviewDate(String interviewDate) {
        this.interviewDate = interviewDate;
    }

    public String getInterviewType() {
        return interviewType;
    }

    public void setInterviewType(String interviewType) {
        this.interviewType = interviewType;
    }
}