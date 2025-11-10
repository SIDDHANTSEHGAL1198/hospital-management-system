package com.hms.patientService.model;

import java.time.LocalDate;

public class Patient {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private LocalDate dob;

    // ✅ Private constructor so object can only be created via builder
    private Patient(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.email = builder.email;
        this.phone = builder.phone;
        this.dob = builder.dob;
    }

    // ✅ Getters (you can generate them using IntelliJ → Right click → Generate → Getter)
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getDob() {
        return dob;
    }

    // ✅ Static inner Builder class
    public static class Builder {
        private Long id;
        private String name;
        private String email;
        private String phone;
        private LocalDate dob;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder dob(LocalDate dob) {
            this.dob = dob;
            return this;
        }

        // ✅ Builds the Patient object
        public Patient build() {
            return new Patient(this);
        }
    }

    // ✅ Optional: toString for debugging
    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", dob=" + dob +
                '}';
    }
}


