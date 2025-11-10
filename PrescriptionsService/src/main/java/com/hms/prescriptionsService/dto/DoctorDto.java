package com.hms.prescriptionsService.dto;

public class DoctorDto {
    private Long doctorId;
    private String name;
    private String email;
    private String phone;
    private String department;
    private String specialization;
    private boolean active;

    public DoctorDto() {}

    public Long getDoctorId() { return doctorId; }
    public void setDoctorId(Long doctorId) { this.doctorId = doctorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public boolean getActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
}
