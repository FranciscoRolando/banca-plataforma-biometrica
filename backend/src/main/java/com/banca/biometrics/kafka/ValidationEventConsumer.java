package com.banca.biometrics.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Consumidor de los eventos de validación. En la implementación real este
 * mensaje alimenta la auditoría y dispara las notificaciones al cliente.
 */
@Component
public class ValidationEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(ValidationEventConsumer.class);

    @KafkaListener(topics = "biometric-validation-events", groupId = "biometrics")
    public void onValidationEvent(String payload) {
        log.info("Evento de validación recibido: {}", payload);
    }
}