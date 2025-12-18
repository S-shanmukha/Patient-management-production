package com.patient_manage.demo.DTO;

import com.patient_manage.demo.exception.validators.CreatePatientValidationGroup;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
// import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class PatientRequestDTO {
    @NotBlank
    @Size(min=1, max=100, message="Name must be between 1 and 100 characters")
    private String name;

    @NotBlank(message="Email cannot be Blank")
    @Email(message="Email should be valid")
    private String email;

    @NotBlank(message="Birthdate cannot be Blank")
    private String birthdate;

    @NotBlank
    @Size(min=1, max=200, message="Address must be between 1 and 200 characters")
    private String address;

    @NotBlank(groups = CreatePatientValidationGroup.class,message="Registered date cannot be blank")
    private String registeredDate;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getBirthdate() {
        return birthdate;
    }
    public void setBirthdate(String birthdate) {
        this.birthdate = birthdate;
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getRegisteredDate() {
        return registeredDate;
    }
    public void setRegisteredDate(String registeredDate) {
        this.registeredDate = registeredDate;
    }

}
