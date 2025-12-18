package com.patient_manage.demo.mapper;

import com.patient_manage.demo.DTO.PatientRequestDTO;
import com.patient_manage.demo.DTO.PatientResponseDTO;
import com.patient_manage.demo.model.Patient;

public class PatientMapper {
    
        public static PatientResponseDTO toDTO(Patient patient) {
            PatientResponseDTO dto = new PatientResponseDTO();
            dto.setId(patient.getId().toString());
            dto.setName(patient.getName());
            dto.setEmail(patient.getEmail());
            dto.setBirthdate(patient.getBirthdate().toString());
            dto.setAddress(patient.getAddress());
            return dto;
        }

        public static Patient toEntity(PatientRequestDTO dto) {
            Patient patient =new Patient();
            patient.setName(dto.getName());
            patient.setAddress(dto.getAddress());
            patient.setBirthdate(java.time.LocalDate.parse(dto.getBirthdate()));
            patient.setEmail(dto.getEmail());
            patient.setRegisteredDate(java.time.LocalDate.parse(dto.getRegisteredDate()));
            return patient;
        } 

}
