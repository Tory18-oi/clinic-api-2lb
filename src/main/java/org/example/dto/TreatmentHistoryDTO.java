package org.example.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class TreatmentHistoryDTO {

    @NotNull(message = "patientId є обов'язковим")
    @Positive(message = "patientId має бути позитивним числом")
    private Long patientId;

    @NotBlank(message = "Деталі лікування не можуть бути порожніми")
    @Size(min = 5, max = 2000, message = "Деталі мають бути від 5 до 2000 символів")
    private String treatmentDetails;

    @NotNull(message = "Дата є обов'язковою")
    @PastOrPresent(message = "Дата не може бути в майбутньому")
    private LocalDate date;

    // Геттери та сеттери
    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public String getTreatmentDetails() {
        return treatmentDetails;
    }

    public void setTreatmentDetails(String treatmentDetails) {
        this.treatmentDetails = treatmentDetails;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}