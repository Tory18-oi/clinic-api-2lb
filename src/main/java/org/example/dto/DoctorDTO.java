package org.example.dto;

import jakarta.validation.constraints.*;

public class DoctorDTO {

    @NotBlank(message = "Ім'я лікаря не може бути порожнім")
    @Size(min = 2, max = 100, message = "Ім'я має бути від 2 до 100 символів")
    private String name;

    @Size(max = 100, message = "Спеціалізація не може перевищувати 100 символів")
    private String specialization;

    @Min(value = 0, message = "Досвід не може бути від'ємним")
    private int experienceYears;

    // Геттери та сеттери
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }
}