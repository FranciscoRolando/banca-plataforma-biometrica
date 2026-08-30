package com.banca.biometrics.domain;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "validation_records")
public class ValidationRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sample_id", nullable = false)
    private String sampleId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ValidationStatus status;

    @Column(name = "similarity_score")
    private Double similarityScore;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    protected ValidationRecord() {
    }

    public ValidationRecord(String sampleId, ValidationStatus status, Double similarityScore) {
        this.sampleId = sampleId;
        this.status = status;
        this.similarityScore = similarityScore;
        this.createdAt = Instant.now();
    }

    public Long getId() {
        return id;
    }

    public String getSampleId() {
        return sampleId;
    }

    public ValidationStatus getStatus() {
        return status;
    }

    public Double getSimilarityScore() {
        return similarityScore;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }
}