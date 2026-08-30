package com.banca.biometrics.service;

import com.banca.biometrics.domain.ValidationRecord;
import com.banca.biometrics.domain.ValidationStatus;
import com.banca.biometrics.kafka.ValidationEventPublisher;
import com.banca.biometrics.repository.ValidationRepository;
import com.banca.biometrics.web.dto.ValidationResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BiometricValidationService {

    private static final Logger log = LoggerFactory.getLogger(BiometricValidationService.class);
    private static final double THRESHOLD_APROBADO = 0.85;
    private static final double THRESHOLD_REVISION = 0.60;

    private final ValidationRepository repository;
    private final OcrProcessor ocrProcessor;
    private final ValidationEventPublisher eventPublisher;

    public BiometricValidationService(ValidationRepository repository,
                                      OcrProcessor ocrProcessor,
                                      ValidationEventPublisher eventPublisher) {
        this.repository = repository;
        this.ocrProcessor = ocrProcessor;
        this.eventPublisher = eventPublisher;
    }

    /**
     * Valida una muestra biométrica, persiste el resultado y lo publica
     * en el bus de eventos para auditoría y notificaciones.
     */
    @Transactional
    public ValidationResponse validate(String sampleId, byte[] image, String documentType) {
        double similarity = computeSimilarity(image);
        ValidationStatus status = toStatus(similarity);

        ValidationRecord record = repository.save(new ValidationRecord(sampleId, status, similarity));
        eventPublisher.publish(record.getId(), sampleId, status.name(), similarity);
        log.info("Validación de {} -> {} (similitud {})", sampleId, status, similarity);

        String ocrText = documentType != null && !documentType.isBlank()
                ? ocrProcessor.process(image)
                : "";

        return new ValidationResponse(record.getId(), sampleId, status.name(), similarity, ocrText);
    }

    @Cacheable("validationCache")
    @Transactional(readOnly = true)
    public ValidationRecord findById(Long id) {
        // El caché evita consultar a la base en lecturas repetidas del backoffice.
        return repository.findById(id).orElse(null);
    }

    private ValidationStatus toStatus(double similarity) {
        if (similarity >= THRESHOLD_APROBADO) {
            return ValidationStatus.APPROVED;
        }
        if (similarity >= THRESHOLD_REVISION) {
            return ValidationStatus.PENDING;
        }
        return ValidationStatus.REJECTED;
    }

    /**
     * Cálculo demo de similitud. En producción este valor lo entrega el
     * motor de biometría del proveedor (face match / fingerprint match).
     */
    private double computeSimilarity(byte[] image) {
        if (image == null || image.length == 0) {
            return 0.0;
        }
        int checksum = 0;
        for (byte b : image) {
            checksum += b & 0xFF;
        }
        return (checksum % 101) / 100.0;
    }
}