package com.patient_manage.demo.model;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;

@Entity
public class Patient {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        private UUID id;

        @NotNull
        private String name;

        @NotNull
        @Email
        @Column(unique=true)
        private String email;

        @NotNull
        @Column(name = "date_of_birth")
        private LocalDate birthdate;

        @NotNull
        private String Address;


        @NotNull
        @Column(name = "registered_date")
        private LocalDate RegisteredDate;

    public UUID getId() {
        return id;
    }
    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }
    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public void setRegisteredDate(LocalDate date){
        this.RegisteredDate=date;
    }
    public LocalDate getRegisteredDate(){
        return RegisteredDate;
    }

    public void setAddress(String address){
        this.Address=address;
    }
    public String getAddress(){
        return Address;
    }


}
