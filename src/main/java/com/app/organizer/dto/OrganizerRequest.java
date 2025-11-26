package com.app.organizer.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record OrganizerRequest(
        @NotBlank String name,
        @Email String email,
        @NotBlank String phone,
        @NotBlank String businessType
) {}

