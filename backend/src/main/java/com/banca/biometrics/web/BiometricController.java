package com.banca.biometrics.web;

import com.banca.biometrics.service.BiometricValidationService;
import com.banca.biometrics.web.dto.ValidationRequest;
import com.banca.biometrics.web.dto.ValidationResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;

@RestController
@RequestMapping("/v1/biometric")
@Tag(name = "Validación biométrica", description = "Endpoints para validar identidad mediante biometría")
@SecurityRequirement(name = "bearerAuth")
public class BiometricController {

    private final BiometricValidationService service;

    public BiometricController(BiometricValidationService service) {
        this.service = service;
    }

    @PostMapping("/validate")
    @Operation(summary = "Valida una muestra biométrica y publica el resultado en el bus de eventos")
    public ResponseEntity<ValidationResponse> validate(@Valid @RequestBody ValidationRequest request) {
        byte[] image = Base64.getDecoder().decode(request.getImage());
        return ResponseEntity.ok(service.validate(request.getSampleId(), image, request.getDocumentType()));
    }
}