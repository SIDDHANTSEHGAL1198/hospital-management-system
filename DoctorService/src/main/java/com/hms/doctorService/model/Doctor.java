package com.hms.doctorService.model;

public class Doctor {

    private Long doctorId;
    private String name;
    private String email;
    private String phone;
    private String department;
    private String specialization;

    // ✅ Add a public no-args constructor
    public Doctor() {
    }

    private Doctor(Builder builder) {
        this.doctorId = builder.doctorId;
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
        this.department = builder.department;
        this.specialization = builder.specialization;
    }

    // ✅ Getters
    public Long getDoctorId() { return doctorId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getDepartment() { return department; }
    public String getSpecialization() { return specialization; }

    // ✅ Builder pattern
    public static class Builder {
        private Long doctorId;
        private String name;
        private String email;
        private String phone;
        private String department;
        private String specialization;

        public Builder doctorId(Long doctorId) { this.doctorId = doctorId; return this; }
        public Builder name(String name) { this.name = name; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder phone(String phone) { this.phone = phone; return this; }
        public Builder department(String department) { this.department = department; return this; }
        public Builder specialization(String specialization) { this.specialization = specialization; return this; }

        public Doctor build() { return new Doctor(this); }
    }

    @Override
    public String toString() {
        return "Doctor{" +
                "doctorId=" + doctorId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", department='" + department + '\'' +
                ", specialization='" + specialization + '\'' +
                '}';
    }
}
