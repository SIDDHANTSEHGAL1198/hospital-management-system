package com.hms.patientsService.dto;

import java.time.LocalDate;

public class PatientDto {
    private Long id;
    private String name;
    private String email;
    private String phone;
    private boolean active;

    public PatientDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public boolean getActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}


