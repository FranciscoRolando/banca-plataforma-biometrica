package com.banca.biometrics.service;

/**
 * Interfaz del procesador de OCR. La implementación real depende del
 * proveedor contratado por el banco; aquí se deja una versión demo que
 * se reemplaza en ambientes productivos.
 */
public interface OcrProcessor {

    String process(byte[] image);
}