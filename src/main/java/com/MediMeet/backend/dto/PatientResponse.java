
package com.MediMeet.backend.dto;

import java.sql.Timestamp;

import java.util.Date;
public class PatientResponse {

    private int id;
    private String name;
    private String email;
    private String phone;
    private Date date_of_birth;;
    private String gender;
    private Timestamp created_at;
    private Timestamp updated_at;

    public PatientResponse(int id, String name, String email,
                           String phone, Date date_of_birth,
                           String gender, Timestamp created_at,
                           Timestamp updated_at) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.date_of_birth = date_of_birth;
        this.gender = gender;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public Date getDate_of_birth() { return date_of_birth; }
    public String getGender() { return gender; }
    public Timestamp getCreated_at() { return created_at; }
    public Timestamp getUpdated_at() { return updated_at; }
}