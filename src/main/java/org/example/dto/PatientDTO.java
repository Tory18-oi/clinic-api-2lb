package org.example.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;


import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class PatientDTO {

    @NotBlank(message = "Ім'я не може бути порожнім")
    @Size(min = 2, max = 100, message = "Ім'я повинно бути від 2 до 100 символів")
    private String name;

    @Past(message = "Дата народження має бути в минулому")
    private LocalDate birthDate;

    @Pattern(regexp = "^\\+?[1-9]\\d{1,14}$", message = "Некоректний формат номера телефону")
    private String phone;

    @Email(message = "Некоректний формат email")
    @NotBlank(message = "Email не може бути порожнім")  // ← ДОДАЙ ЦЕ

    @Size(max = 100)
    private String email;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}