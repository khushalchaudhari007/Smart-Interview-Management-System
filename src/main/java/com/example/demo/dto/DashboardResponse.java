package com.example.demo.dto;

public class DashboardResponse {

    private long totalCandidates;
    private long appliedCandidates;
    private long scheduledCandidates;
    private long selectedCandidates;
    private long rejectedCandidates;

    // Default Constructor
    public DashboardResponse() {
    }

    // Parameterized Constructor
    public DashboardResponse(long totalCandidates,
                             long appliedCandidates,
                             long scheduledCandidates,
                             long selectedCandidates,
                             long rejectedCandidates) {

        this.totalCandidates = totalCandidates;
        this.appliedCandidates = appliedCandidates;
        this.scheduledCandidates = scheduledCandidates;
        this.selectedCandidates = selectedCandidates;
        this.rejectedCandidates = rejectedCandidates;
    }

    public long getTotalCandidates() {
        return totalCandidates;
    }

    public void setTotalCandidates(long totalCandidates) {
        this.totalCandidates = totalCandidates;
    }

    public long getAppliedCandidates() {
        return appliedCandidates;
    }

    public void setAppliedCandidates(long appliedCandidates) {
        this.appliedCandidates = appliedCandidates;
    }

    public long getScheduledCandidates() {
        return scheduledCandidates;
    }

    public void setScheduledCandidates(long scheduledCandidates) {
        this.scheduledCandidates = scheduledCandidates;
    }

    public long getSelectedCandidates() {
        return selectedCandidates;
    }

    public void setSelectedCandidates(long selectedCandidates) {
        this.selectedCandidates = selectedCandidates;
    }

    public long getRejectedCandidates() {
        return rejectedCandidates;
    }

    public void setRejectedCandidates(long rejectedCandidates) {
        this.rejectedCandidates = rejectedCandidates;
    }
}