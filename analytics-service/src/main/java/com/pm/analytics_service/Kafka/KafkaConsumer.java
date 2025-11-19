package com.pm.analytics_service.Kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import patient.events.PatientEvent;

@Slf4j
@Service
public class KafkaConsumer {

    public KafkaConsumer() {
        log.info("KafkaConsumer initialized - ready to consume from 'patient' topic");
    }

    @KafkaListener(topics = "patient", groupId = "analytics-service")
    public void consumePatientEvent(byte[] event) {
        log.info("Received message from Kafka topic 'patient'");
        try{
            PatientEvent patientEvent = PatientEvent.parseFrom(event);

            log.info("Received patient data : patient email {}, patient name {}, patient id {}, event type {}",
                    patientEvent.getEmail(),
                    patientEvent.getName(),
                    patientEvent.getPatientId(),
                    patientEvent.getEventType()
            );
        }catch (Exception e){
            log.error("Failed to parse patient event: {}", e.getMessage(), e);
        }
    }
}
