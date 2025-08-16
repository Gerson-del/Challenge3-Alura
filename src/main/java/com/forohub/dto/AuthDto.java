package com.forohub.dto;

import jakarta.validation.constraints.NotBlank;

public record AuthDto(
        @NotBlank String email,
        @NotBlank String contrasena
) {}