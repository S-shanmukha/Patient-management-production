package com.patient_manage.demo.kafka;

// import org.hibernate.engine.jdbc.env.internal.LobCreationLogging_.logger;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.patient_manage.demo.model.Patient;

import patient_event.PatientEvent;


@lombok.extern.slf4j.Slf4j
@Service
public class kafkaProducer {
    
        private KafkaTemplate<String, byte[]> kafkaTemplate;

        public kafkaProducer(KafkaTemplate<String, byte[]> kafkaTemplate) {
            this.kafkaTemplate = kafkaTemplate;
        }

        public void sendEvent(Patient patient) {
            PatientEvent patientEvent = PatientEvent.newBuilder()
                    .setPatientId(patient.getId().toString())
                    .setName(patient.getName())
                    .setEmail(patient.getEmail())
                    .setEventType("CREATED")
                    .build();

            try{kafkaTemplate.send("patient_events", patientEvent.toByteArray());}
            catch(Exception e){
                log.error("Error while sending patient event to Kafka: " + e.getMessage());
            }
        }

}
