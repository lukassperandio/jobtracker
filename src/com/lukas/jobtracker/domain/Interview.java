package com.lukas.jobtracker.domain;

import com.lukas.jobtracker.domain.enums.InterviewType;

import java.time.LocalDate;

public class Interview {

    private final LocalDate date;
    private final InterviewType type;
    private String notes;

    Interview(LocalDate date, InterviewType type){
        if(date == null) {
            throw new IllegalArgumentException("Date is required");
        }
        if(type == null) {
            throw new IllegalArgumentException("Type is required");
        }
        this.date = date;
        this.type = type;
    }

    public LocalDate getDate() {
        return date;
    }
    public InterviewType getType() {
        return type;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
