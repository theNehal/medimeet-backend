package com.MediMeet.backend.dto;

import java.sql.Timestamp;

public class DoctorResponse {

    private int id;
    private String name;
    private String specialization;
    private String available_days;
    private String email;
    private Timestamp created_at;
    private Timestamp updated_at;

    public DoctorResponse(int id, String name, String specialization,
                          String available_days, String email,
                          Timestamp created_at, Timestamp updated_at) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.available_days = available_days;
        this.email = email;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public String getAvailable_days() { return available_days; }
    public String getEmail() { return email; }
    public Timestamp getCreated_at() { return created_at; }
    public Timestamp getUpdated_at() { return updated_at; }
}
