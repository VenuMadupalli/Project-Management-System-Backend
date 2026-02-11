package com.venu.employee_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Positive;

public record EmployeeRequest(
        @NotBlank
        String name,
        @Email
        String email,
        @NotBlank
        String department,
        @Positive
        double salary
) {
}
