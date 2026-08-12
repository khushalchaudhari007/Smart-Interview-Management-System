package com.example.demo.dto;

public class DashboardDTO {

    private long totalUsers;
    private long totalCandidates;
    private long totalInterviews;

    private long selectedCandidates;
    private long rejectedCandidates;
    private long pendingCandidates;

    private long todayInterviews;
    private long upcomingInterviews;

    public DashboardDTO() {
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalCandidates() {
        return totalCandidates;
    }

    public void setTotalCandidates(long totalCandidates) {
        this.totalCandidates = totalCandidates;
    }

    public long getTotalInterviews() {
        return totalInterviews;
    }

    public void setTotalInterviews(long totalInterviews) {
        this.totalInterviews = totalInterviews;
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

    public long getPendingCandidates() {
        return pendingCandidates;
    }

    public void setPendingCandidates(long pendingCandidates) {
        this.pendingCandidates = pendingCandidates;
    }

    public long getTodayInterviews() {
        return todayInterviews;
    }

    public void setTodayInterviews(long todayInterviews) {
        this.todayInterviews = todayInterviews;
    }

    public long getUpcomingInterviews() {
        return upcomingInterviews;
    }

    public void setUpcomingInterviews(long upcomingInterviews) {
        this.upcomingInterviews = upcomingInterviews;
    }
}