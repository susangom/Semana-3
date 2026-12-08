package com.susan.citas.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.susan.common.dto.medicos.DatosMedico;
import com.susan.common.dto.pacientes.DatosPaciente;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record CitaResponse(
        @Schema(description = "Identificador unico de la cita", example = "5")
        Long id,
        @Schema(description = "Informacion del paciente asociado a la cita")
        DatosPaciente paciente,
        @Schema(description = "Informacion del medico que atendio la cita")
        DatosMedico medico,
        @Schema(description = "Fecha y hora programada para la cita",
                example = "25/09/2026 10:30",
                type = "string",
                format = "data-time")
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
        LocalDateTime fechaCita,
        @Schema(description = "Descripcion de los sintomas que presenta el paciente",
                example = "El paciente presenta dolor de cabeza intenso y fiebre desde hace dos dias")
        String sintomas,
        @Schema(description = "IEstado actual de la cita", example = "Confirmada por el paciente")
        String estadoCita
) {}
