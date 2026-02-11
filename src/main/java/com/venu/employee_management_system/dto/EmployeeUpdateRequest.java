package com.venu.employee_management_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record EmployeeUpdateRequest(
        @NotBlank
        String name,
        @NotBlank
        String department,
        @Positive
        double salary
) {
}
