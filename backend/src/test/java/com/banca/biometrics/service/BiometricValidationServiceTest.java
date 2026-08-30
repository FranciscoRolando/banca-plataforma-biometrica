package com.banca.biometrics.service;

import com.banca.biometrics.domain.ValidationRecord;
import com.banca.biometrics.kafka.ValidationEventPublisher;
import com.banca.biometrics.repository.ValidationRepository;
import com.banca.biometrics.web.dto.ValidationResponse;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BiometricValidationServiceTest {

    @Mock
    private ValidationRepository repository;

    @Mock
    private OcrProcessor ocrProcessor;

    @Mock
    private ValidationEventPublisher eventPublisher;

    @Test
    void muestraConSimilitudMediaQuedaEnRevision() {
        // bytes elegidos a propósito: suman 60 -> 60.0/100 = 0.60 (PENDING)
        byte[] imagen = {10, 20, 30};
        when(repository.save(any(ValidationRecord.class))).thenAnswer(inv -> {
            ValidationRecord record = inv.getArgument(0);
            ReflectionTestUtils.setField(record, "id", 42L);
            return record;
        });
        when(ocrProcessor.process(any())).thenReturn("DOC-abc");

        BiometricValidationService service =
                new BiometricValidationService(repository, ocrProcessor, eventPublisher);
        ValidationResponse response = service.validate("SMP-1", imagen, "INE");

        assertEquals("PENDING", response.getStatus());
        assertEquals(0.60, response.getSimilarityScore());
        assertEquals("SMP-1", response.getSampleId());
        verify(eventPublisher).publish(eq(42L), eq("SMP-1"), eq("PENDING"), eq(0.60));
    }

    @Test
    void imagenVaciaQuedaRechazada() {
        when(repository.save(any(ValidationRecord.class))).thenAnswer(inv -> inv.getArgument(0));

        BiometricValidationService service =
                new BiometricValidationService(repository, ocrProcessor, eventPublisher);
        ValidationResponse response = service.validate("SMP-2", new byte[0], "INE");

        assertEquals("REJECTED", response.getStatus());
        assertEquals(0.0, response.getSimilarityScore());
    }
}