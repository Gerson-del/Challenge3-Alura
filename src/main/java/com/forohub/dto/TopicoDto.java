package com.forohub.dto;

import com.forohub.entity.StatusTopico;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record TopicoDto(
        Long id,
        @NotBlank String titulo,
        @NotBlank String mensaje,
        String fechaCreacion,
        StatusTopico status,
        @NotNull Long autorId,
        @NotNull Long cursoId
) {}