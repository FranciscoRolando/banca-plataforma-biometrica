package com.banca.biometrics.service;

import org.springframework.stereotype.Service;

import java.util.Arrays;

/**
 * Implementación de demostración del OCR. En ambientes reales esta clase
 * no se compila o se reemplaza por el SDK del proveedor de OCR.
 */
@Service
public class OcrProcessorStub implements OcrProcessor {

    @Override
    public String process(byte[] image) {
        if (image == null || image.length == 0) {
            return "";
        }
        // En el flujo real aquí se envía la imagen al motor OCR y se devuelve
        // el texto extraído. Con este hash determinista simulamos esa salida.
        return "DOC-" + Integer.toHexString(Arrays.hashCode(image));
    }
}