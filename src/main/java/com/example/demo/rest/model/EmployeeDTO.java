package com.example.demo.rest.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

// Daten, die zwischen Frontend und Backend als JSON ausgetauscht werden
public record EmployeeDTO(
        Long id,
        @NotBlank String firstname,
        @NotBlank String lastname,
        @Email String email) {
}
