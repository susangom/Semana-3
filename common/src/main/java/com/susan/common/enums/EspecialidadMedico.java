package com.susan.common.enums;

import com.sun.jdi.PrimitiveValue;
import com.susan.common.exceptions.DatoInvalidoException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.Objects;

@RequiredArgsConstructor
@Getter
public enum EspecialidadMedico {
    MEDICINA_GENERAL(1L, "Medicina General"),
    PEDIATRIA(2L, "Pediatría"),
    CARDIOLOGIA(3L, "Cardiología"),
    DERMATOLOGIA(4L, "Dermatología"),
    NEUROLOGIA(5L, "Neurología"),
    GINECOLOGIA(6L, "Ginecología"),
    PSIQUIATRIA(7L, "Psiquiatría"),
    TRAUMOTOLOGIA(8L, "Traumatología"),
    ONCOLOGIA(9L, "Oncología"),
    OTIRRINOLARINGOLOGIA(10L, "Otirrinolarngología"),
    OFTAMOLOGIA(11L, "Oftamoligía"),
    ENDOCRINOLOGIA(12L, "Endocrinología"),
    NEFROLOGIA(1L, "Neurología"),
    REUMATOLOGIA(14L, "Reumatología"),
    UROLOGIA(15L, "Urología");

    private final Long codigo;
    private final String descripcion;

    public static EspecialidadMedico obtenerEspecialidadPorCodigo(Long codigo){
        for(EspecialidadMedico e : values()){
            if (Objects.equals(e.codigo, codigo)){
                return e;
            }
        }
        throw new DatoInvalidoException("Codigo de especialidad no valido: " + codigo);

        }

}
