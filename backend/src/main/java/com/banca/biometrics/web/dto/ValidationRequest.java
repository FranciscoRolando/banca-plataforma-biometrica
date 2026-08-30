package com.banca.biometrics.web.dto;

import jakarta.validation.constraints.NotBlank;

public class ValidationRequest {

    @NotBlank(message = "El identificador de la muestra es obligatorio")
    private String sampleId;

    @NotBlank(message = "La imagen en base64 es obligatoria")
    private String image;

    @NotBlank(message = "El tipo de documento es obligatorio")
    private String documentType;

    public String getSampleId() {
        return sampleId;
    }

    public void setSampleId(String sampleId) {
        this.sampleId = sampleId;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }
}