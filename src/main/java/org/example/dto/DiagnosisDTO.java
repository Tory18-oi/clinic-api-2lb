package org.example.dto;

import jakarta.validation.constraints.*;

public class DiagnosisDTO {

    @NotNull(message = "visitId є обов'язковим")
    @Positive(message = "visitId має бути позитивним числом")
    private Long visitId;

    @NotNull(message = "patientId є обов'язковим")
    @Positive
    private Long patientId;

    @NotBlank(message = "Опис діагнозу не може бути порожнім")
    @Size(min = 5, max = 500, message = "Опис має бути від 5 до 500 символів")
    private String description;

    // Геттери та сеттери
    public Long getVisitId() {
        return visitId;
    }

    public void setVisitId(Long visitId) {
        this.visitId = visitId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    public Long getPatientId() { return patientId; }
    public void setPatientId(Long patientId) { this.patientId = patientId;}
}