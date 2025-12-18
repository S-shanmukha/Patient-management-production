package com.patient_manage.demo.DTO;

public class PatientResponseDTO {
    private String id;
    private String name;
    private String email;
    private String birthdate;
    private String address;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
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

}
