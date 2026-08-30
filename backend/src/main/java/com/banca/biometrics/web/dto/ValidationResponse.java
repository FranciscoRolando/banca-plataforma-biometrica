package com.banca.biometrics.web.dto;

public class ValidationResponse {

    private final Long recordId;
    private final String sampleId;
    private final String status;
    private final double similarityScore;
    private final String ocrText;

    public ValidationResponse(Long recordId, String sampleId, String status,
                              double similarityScore, String ocrText) {
        this.recordId = recordId;
        this.sampleId = sampleId;
        this.status = status;
        this.similarityScore = similarityScore;
        this.ocrText = ocrText;
    }

    public Long getRecordId() {
        return recordId;
    }

    public String getSampleId() {
        return sampleId;
    }

    public String getStatus() {
        return status;
    }

    public double getSimilarityScore() {
        return similarityScore;
    }

    public String getOcrText() {
        return ocrText;
    }
}