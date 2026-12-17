package com.lukas.jobtracker.domain;

import com.lukas.jobtracker.domain.enums.ApplicationStatus;
import com.lukas.jobtracker.domain.enums.InterviewType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class JobApplication {

    private final int id;
    private static int counter;
    private final Company company;
    private final String position;
    private final LocalDate submissionDate;
    private ApplicationStatus status = ApplicationStatus.SENT;
    private final List<Interview> interviews = new ArrayList<>();
    private final List<String> notes = new ArrayList<>();
    private LocalDate reapplyDate;

    public JobApplication(Company company, String position, LocalDate submissionDate) {
        if(company == null) {
            throw new IllegalArgumentException("Company is required");
        }
        if(position == null || position.isBlank()){
            throw new IllegalArgumentException("Position is required");
        }
        if(submissionDate == null) {
            throw new IllegalArgumentException("Submission date is required");
        }
        this.company = company;
        this.position = position;
        this.submissionDate = submissionDate;
        counter++;
        id = counter;
    }

    public int getId() {
        return id;
    }

    public Company getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public LocalDate getSubmissionDate() {
        return submissionDate;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public List<Interview> getInterviews() {
        return List.copyOf(interviews);
    }

    private void ensureActive(){
        if(status.equals(ApplicationStatus.OFFER) ||
                status.equals(ApplicationStatus.REJECTED) ||
                status.equals(ApplicationStatus.WITHDRAWN)) {
            throw new IllegalStateException("Application already closed: " + status);
        }
    }

    public void scheduleInterview(LocalDate interviewDate, InterviewType interviewType) {
       ensureActive();
       Interview scheduledInterview = new Interview(interviewDate, interviewType);
       status = ApplicationStatus.INTERVIEWING;
       interviews.add(scheduledInterview);
    }

    public void recordOffer() {
        ensureActive();
        status = ApplicationStatus.OFFER;
    }

    public void recordRejection() {
        ensureActive();
        status = ApplicationStatus.REJECTED;
    }

    public void withdraw() {
        ensureActive();
        status = ApplicationStatus.WITHDRAWN;
    }

    @Override
    public String toString() {
        return "JobApplication { " +
                "id = " + id +
                ", company = " + company.getName() +
                ", position = '" + position + '\'' +
                ", status = " + status +
                ", interviews = " + interviews.size() +
                "}";
    }

    public List<String> getNotes() {
        return List.copyOf(notes);
    }

    public void addNote(String note) {
        if(note == null || note.isBlank()) {
            throw new IllegalArgumentException("Note is required");
        }
        this.notes.add(note);
    }

    public LocalDate getReapplyDate() {
        return reapplyDate;
    }

    public void scheduleReapplication(LocalDate date) {
        if(status != ApplicationStatus.REJECTED){
            throw new IllegalStateException("Only rejected applications can be rescheduled");
        }
        if(date == null) {
            throw new IllegalArgumentException("Reapply date is required");
        }
        if(!date.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Reapply date must be in the future");
        }
        this.reapplyDate = date;
    }

    public boolean isReadyToReapply(LocalDate today){
        if(today == null) {
            throw new IllegalArgumentException("Today is required");
        }
        if(reapplyDate == null) {
            return false;
        }
        if(!reapplyDate.isAfter(today)) {
            return true;
        }
        return false;
    }
}
