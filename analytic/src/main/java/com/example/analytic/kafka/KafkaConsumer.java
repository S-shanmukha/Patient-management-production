package com.example.analytic.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.google.protobuf.InvalidProtocolBufferException;

import lombok.extern.slf4j.Slf4j;
import patient_event.PatientEvent;


@Slf4j
@Service
public class KafkaConsumer {

    @KafkaListener(topics = "patient_events", groupId = "analytic_group")
    public void consumeEvent(byte[] eventData) {
        try {
            PatientEvent patientEvent= PatientEvent.parseFrom(eventData);
            log.info("Consumed Patient Event: ID={}, Name={}, Email={}, EventType={}",
                patientEvent.getPatientId(),
                patientEvent.getName(),
                patientEvent.getEmail(),
                patientEvent.getEventType());
        } catch (InvalidProtocolBufferException e) {
            log.error("Failed to parse PatientEvent from Kafka message", e);
        }          
    }
}
