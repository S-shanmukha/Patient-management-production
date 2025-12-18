package com.patient_manage.demo.service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.apache.kafka.clients.producer.KafkaProducer;
import org.checkerframework.checker.units.qual.K;
import org.springframework.stereotype.Service;
// import org.springframework.web.bind.annotation.RequestBody;

import com.google.api.Billing;
import com.patient_manage.demo.DTO.PatientRequestDTO;
import com.patient_manage.demo.DTO.PatientResponseDTO;
import com.patient_manage.demo.exception.EmailAlreadyExist;
import com.patient_manage.demo.exception.PatientNotFoundException;
import com.patient_manage.demo.grpc.BillingServiceGrpcClient;
import com.patient_manage.demo.kafka.kafkaProducer;
import com.patient_manage.demo.mapper.PatientMapper;
import com.patient_manage.demo.model.Patient;
import com.patient_manage.demo.repository.PatientRepository;

// import jakarta.validation.Valid;

// import jakarta.validation.Valid;

@Service
public class PatientService {
    private PatientRepository patientRepository;
    private BillingServiceGrpcClient billingServiceGrpcClient;
    private kafkaProducer kafkaproducer;

    public PatientService(PatientRepository patientRepository, BillingServiceGrpcClient billingServiceGrpcClient, kafkaProducer kafkaproducer) {
        this.patientRepository = patientRepository;
        this.billingServiceGrpcClient = billingServiceGrpcClient;
        this.kafkaproducer = kafkaproducer;
    }

    public List<PatientResponseDTO> getAllPatients() {
        List<Patient> patients = patientRepository.findAll();
        List<PatientResponseDTO> dtoList =new ArrayList<>();
        for(Patient patient: patients){
            dtoList.add(PatientMapper.toDTO(patient));
        }
        return dtoList;
    }

    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        if(patientRepository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreadyExist("Email ALready Exist");
        }

        Patient newPatient =patientRepository.save(PatientMapper.toEntity(patientRequestDTO));

        billingServiceGrpcClient.getBill(newPatient.getId().toString(),newPatient.getName(),newPatient.getEmail());

        // kafkaproducer.sendEvent(newPatient);

        return PatientMapper.toDTO(newPatient);
    }

    public PatientResponseDTO UpdatePatient(UUID id, PatientRequestDTO patientRequestDTO){
        Patient existingPatient = patientRepository.findById(id).orElseThrow(()-> new PatientNotFoundException("Patient not found with id: " + id));

        if(patientRepository.existsByEmailAndIdNot(patientRequestDTO.getEmail(), id)) {
            throw new EmailAlreadyExist("Email ALready Exist");
        }


        existingPatient.setName(patientRequestDTO.getName());
        existingPatient.setEmail(patientRequestDTO.getEmail());
        existingPatient.setBirthdate(java.time.LocalDate.parse(patientRequestDTO.getBirthdate()));
        existingPatient.setAddress(patientRequestDTO.getAddress());
        patientRepository.save(existingPatient);
        return PatientMapper.toDTO(existingPatient);
    }

    public void deletePatient(UUID id){
        Patient existingPatient = patientRepository.findById(id).orElseThrow(()-> new PatientNotFoundException("Patient not found with id: " + id));
        patientRepository.delete(existingPatient);
    }
    
}
