package com.venu.employee_management_system.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record EmployeeResponse(
        String name,
        String email,
        String department,
        double salary
) {
}
