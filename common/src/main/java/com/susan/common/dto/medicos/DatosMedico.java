package com.susan.common.dto.medicos;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Datos medicos asociados a una cita")
public record DatosMedico(
        @Schema(description = "Nombre completo del medico", example = "Christian Garcia Lopes")
        String nombre,
        @Schema(description = "Cedula profesional de medico", example = "123456789012")
        String cedulaProfesional,
        @Schema(description = "Nombre de la especialidad medica", example = "Cardiologia")
        String especialidad
) {}
