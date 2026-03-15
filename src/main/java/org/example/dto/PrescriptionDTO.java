package org.example.dto;

import jakarta.validation.constraints.*;

public class PrescriptionDTO {

    @NotNull(message = "visitId є обов'язковим")
    @Positive(message = "visitId має бути позитивним числом")
    private Long visitId;

    @NotBlank(message = "Назва ліків/процедури не може бути порожньою")
    @Size(min = 2, max = 200, message = "Назва має бути від 2 до 200 символів")
    private String medication;

    @NotBlank(message = "Інструкції не можуть бути порожніми")
    @Size(min = 5, max = 1000, message = "Інструкції мають бути від 5 до 1000 символів")
    private String instructions;

    // Геттери та сеттери
    public Long getVisitId() {
        return visitId;
    }

    public void setVisitId(Long visitId) {
        this.visitId = visitId;
    }

    public String getMedication() {
        return medication;
    }

    public void setMedication(String medication) {
        this.medication = medication;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }
}