package org.example.model;

import java.time.LocalDate;

public class TreatmentHistory {

    private Long id;
    private Long patientId;
    private String treatmentDetails;
    private LocalDate date;

    public TreatmentHistory(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public Long getPatientId(){ return patientId; }
    public void setPatientId(Long patientId){ this.patientId = patientId; }

    public String getTreatmentDetails(){ return treatmentDetails; }
    public void setTreatmentDetails(String treatmentDetails){ this.treatmentDetails = treatmentDetails; }

    public LocalDate getDate(){ return date; }
    public void setDate(LocalDate date){ this.date = date; }
}