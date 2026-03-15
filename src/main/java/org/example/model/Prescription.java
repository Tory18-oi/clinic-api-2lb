package org.example.model;

public class Prescription {

    private Long id;
    private Long visitId;
    private String medication;
    private String instructions;

    public Prescription(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public Long getVisitId(){ return visitId; }
    public void setVisitId(Long visitId){ this.visitId = visitId; }

    public String getMedication(){ return medication; }
    public void setMedication(String medication){ this.medication = medication; }

    public String getInstructions(){ return instructions; }
    public void setInstructions(String instructions){ this.instructions = instructions; }
}