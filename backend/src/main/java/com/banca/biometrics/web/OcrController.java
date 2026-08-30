package com.banca.biometrics.web;

import com.banca.biometrics.service.OcrProcessor;
import com.banca.biometrics.web.dto.OcrRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Base64;
import java.util.Map;

@RestController
@RequestMapping("/v1/ocr")
@Tag(name = "OCR", description = "Extracción de texto de documentos de identidad")
@SecurityRequirement(name = "bearerAuth")
public class OcrController {

    private final OcrProcessor ocrProcessor;

    public OcrController(OcrProcessor ocrProcessor) {
        this.ocrProcessor = ocrProcessor;
    }

    @PostMapping("/process")
    @Operation(summary = "Procesa la imagen de un documento y devuelve el texto extraído")
    public ResponseEntity<Map<String, String>> process(@Valid @RequestBody OcrRequest request) {
        byte[] image = Base64.getDecoder().decode(request.getImage());
        return ResponseEntity.ok(Map.of("text", ocrProcessor.process(image)));
    }
}