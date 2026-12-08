package com.susan.common.dto.pacientes;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Schema(description = "Datos necesarios para registrar o actualizar un paciente")
public record PacienteRequest(
        @Schema(description = "Nombre completo del paciente", example = "Juan")
        @NotBlank(message = "El nombre es requerido")
        @Size(min = 1, max = 50, message = "El nombre debe tener entre 1 y 50 caracteres")
        String nombre,

        @Schema(description = "Apellido paterno del paciente", example = "Pérez")
        @NotBlank(message = "El apellido paterno es requerido")
        @Size(min = 1, max = 50, message = "El apellido paterno debe tener entre 1 y 50 caracteres")
        String apellidoPaterno,

        @Schema(description = "Apellido materno del paciente", example = "Gomez")
        @NotBlank(message = "El apellido materno es requerido")
        @Size(min = 1, max = 50, message = "El apellido materno debe tener entre 1 y 50 caracteres")
        String apellidoMaterno,

        @Schema(description = "Edad del paciente", example = "30")
        @Min( value = 1, message = "El edad del paciente debe ser mayor a 1")
        @Max( value = 1, message = "El edad del paciente debe ser menor a 100")
        @NotBlank(message = "La edad es requerida")
        Short edad,

        @Schema(description = "Peso del paciente", example = "75.5")
        @NotBlank(message = "El peso es requerido")
        @DecimalMin( value = "1.1", message = "El peso del paciente debe ser mayor o igual a 0.1")
        @DecimalMax( value = "200", message = "El peso del paciente debe ser menor o igual a 200")
        BigDecimal peso,

        @Schema(description = "Estatura del paciente", example = "1.75")
        @NotBlank(message = "El estatura es requerido")
        @DecimalMin( value = "1.1", message = "La estatura del paciente debe ser mayor a 1.0")
        @DecimalMax( value = "2.0", message = "La estatura del paciente debe ser menor a 2.0")
        BigDecimal estatura,

        @Schema(description = "Email del maestro", example = "juan.perez@gmail.com")
        @NotBlank(message = "El email es requerido")
        @Size(max = 100, message = "El email debe tener entre 8 y 100 caracteres")
        @Email(message = "El email debe tener un formato válido (juan.perez@gmail.com)")
        String email,

        @Schema(description = "Teléfono del paciente", example = "5512345678")
        @NotBlank(message = "El teléfono es requerido")
        @Pattern(regexp = "^[0-9]{10}", message = "El teléfono debe contener solo 10 dígitos")
        String telefono,

        @Schema(description = "Teléfono del maestro",
                example = "Av. Reforma 123, Colonia Centro, Ciudad de México")
        @NotBlank(message = "El apellido materno es requerido")
        @Size(max = 150, message = "El apellido materno debe tener entre 1 y 150 caracteres")
        String direccion
) {}
