package org.example.model;

public class Diagnosis {

    private Long id;
    private Long visitId;
    private String description;

    public Diagnosis(){}

    public Long getId(){ return id; }
    public void setId(Long id){ this.id = id; }

    public Long getVisitId(){ return visitId; }
    public void setVisitId(Long visitId){ this.visitId = visitId; }

    public String getDescription(){ return description; }
    public void setDescription(String description){ this.description = description; }
}