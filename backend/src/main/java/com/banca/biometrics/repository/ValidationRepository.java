package com.banca.biometrics.repository;

import com.banca.biometrics.domain.ValidationRecord;
import com.banca.biometrics.domain.ValidationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ValidationRepository extends JpaRepository<ValidationRecord, Long> {

    List<ValidationRecord> findByStatus(ValidationStatus status);
}