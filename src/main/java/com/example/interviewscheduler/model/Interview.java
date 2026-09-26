package com.example.interviewscheduler.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Interview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String candidateName;
    private String position;
    private String date;

    public Interview() {}
    public Interview(String candidateName, String position, String date) {
        this.candidateName = candidateName;
        this.position = position;
        this.date = date;
    }

    public int getId() { return id; }
    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}
