package com.banca.biometrics.web.dto;

import jakarta.validation.constraints.NotBlank;

public class OcrRequest {

    @NotBlank(message = "La imagen en base64 es obligatoria")
    private String image;

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }
}