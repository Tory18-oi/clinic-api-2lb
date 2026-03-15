package org.example.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class PaymentDTO {

    @NotNull(message = "visitId є обов'язковим")
    @Positive(message = "visitId має бути позитивним числом")
    private Long visitId;

    @NotNull(message = "Сума платежу є обов'язковою")
    @PositiveOrZero(message = "Сума не може бути від'ємною")
    @DecimalMin(value = "0.0", inclusive = true, message = "Сума не може бути меншою за 0")
    private Double amount;

    @NotNull(message = "Дата платежу є обов'язковою")
    @PastOrPresent(message = "Дата платежу не може бути в майбутньому")
    private LocalDate date;

    // Геттери та сеттери
    public Long getVisitId() {
        return visitId;
    }

    public void setVisitId(Long visitId) {
        this.visitId = visitId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}