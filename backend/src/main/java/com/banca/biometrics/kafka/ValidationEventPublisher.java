package com.banca.biometrics.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Publica eventos de validación en el tópico de Kafka. Otros servicios
 * (auditoría, notificaciones, backoffice) se suscriben a estos eventos.
 */
@Component
public class ValidationEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(ValidationEventPublisher.class);
    private static final String TOPIC = "biometric-validation-events";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ValidationEventPublisher(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publish(Long recordId, String sampleId, String status, double similarity) {
        Map<String, Object> event = new LinkedHashMap<>();
        event.put("recordId", recordId);
        event.put("sampleId", sampleId);
        event.put("status", status);
        event.put("similarity", similarity);
        event.put("timestamp", System.currentTimeMillis());

        try {
            String payload = objectMapper.writeValueAsString(event);
            kafkaTemplate.send(TOPIC, sampleId, payload);
            log.debug("Evento publicado para la muestra {}", sampleId);
        } catch (JsonProcessingException e) {
            log.warn("No se pudo serializar el evento para la muestra {}: {}", sampleId, e.getMessage());
        }
    }
}