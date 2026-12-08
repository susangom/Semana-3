package com.susan.common.dto.pacientes;

import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Schema(description = "Datos de un paciente")
public record PacienteResponse(
        @Schema(description = "ID del paciente", example = "1")
        Long id,

        @Schema(description = "Nombre completo del paciente", example = "Juan Pérez Gomez")
        String nombre,

        @Schema(description = "Edad del paciente", example = "30")
        Short edad,
        @Schema(description = "Peso del paciente", example = "75.5")
        BigDecimal peso,
        @Schema(description = "Estatura del paciente", example = "1.75")
        BigDecimal estatura,
        @Schema(description = "Imc del paciente", example = "24.653061224489797")
        Double imc,
        @Schema(description = "Email del maestro", example = "juan.perez@gmail.com")
        String email,
        @Schema(description = "Teléfono del maestro", example = "1234567890")
        String telefono,
        @Schema(description = "Teléfono del maestro",
                example = "Av. Reforma 123, Colonia Centro, Ciudad de México")
        String direccion,
        @Schema(description = "Numero de expendiente",
                example = "5X5X1X2X3X4X5X6X7X8X")
        String numExpediente
) {
}
