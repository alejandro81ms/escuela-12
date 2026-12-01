package com.alejandro.escuela.dto.datos;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

public record DatosCalificacion(
        @Schema(description = "Nombre del curso", example = "Español")
        String curso,

        @Schema(description = "Periodo", example = "2025-01")
        String periodo,

        @Schema(description = "Califiación", example = "9.8")
        BigDecimal calificacion
) {
}
