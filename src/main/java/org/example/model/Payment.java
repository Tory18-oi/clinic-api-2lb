package org.example.model;

import java.time.LocalDate;

public class Payment {

    private Long id;
    private Long visitId;
    private Double amount;
    private LocalDate date;

    public Payment(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public Long getVisitId(){ return visitId; }
    public void setVisitId(Long visitId){ this.visitId = visitId; }

    public Double getAmount(){ return amount; }
    public void setAmount(Double amount){ this.amount = amount; }

    public LocalDate getDate(){ return date; }
    public void setDate(LocalDate date){ this.date = date; }
}