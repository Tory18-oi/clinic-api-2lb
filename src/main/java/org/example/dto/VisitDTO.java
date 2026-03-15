package org.example.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class VisitDTO {

    @NotNull(message = "patientId є обов'язковим")
    @Positive(message = "patientId має бути позитивним числом")
    private Long patientId;

    @NotNull(message = "doctorId є обов'язковим")
    @Positive(message = "doctorId має бути позитивним числом")
    private Long doctorId;

    @NotNull(message = "Дата візиту є обов'язковою")
    @PastOrPresent(message = "Дата візиту не може бути в майбутньому")
    private LocalDate visitDate;

    @NotBlank(message = "Статус візиту не може бути порожнім")
    @Size(max = 50, message = "Статус не може перевищувати 50 символів")
    private String status;

    // геттери та сеттери
    public Long getPatientId() {
        return patientId;
    }

    public void setPatientId(Long patientId) {
        this.patientId = patientId;
    }

    public Long getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Long doctorId) {
        this.doctorId = doctorId;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public void setVisitDate(LocalDate visitDate) {
        this.visitDate = visitDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}