
package com.MediMeet.backend.dto;

import java.sql.Timestamp;

public class AdminResponse {

    private int id;
    private String name;
    private String email;
    private String role;
    private Timestamp created_at;
    private Timestamp updated_at;

    public AdminResponse(int id, String name, String email,
                         String role, Timestamp created_at,
                         Timestamp updated_at) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }

    public Timestamp getCreated_at() {
        return created_at;
    }

    public Timestamp getUpdated_at() {
        return updated_at;
    }
}

