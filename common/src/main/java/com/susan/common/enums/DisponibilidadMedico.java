package com.susan.common.enums;

import com.susan.common.exceptions.DatoInvalidoException;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import java.util.Objects;


@RequiredArgsConstructor
@Getter
public enum DisponibilidadMedico {
    DISPONNIBLE(1L,"Disponible para atender pacientes"),
    EN_CONSULTA(2L, "Atendiendo a un paciente"),
    FUERA_DE_TURNO(3L, "No se encuentra turno"),
    DE_GUARDIA(4L, "Disponible bajo la guardia"),
    NO_DISPONIBLE(5L,"No disponible por el momento");

    private final Long codigo;
    private final String descripcion;
    public static DisponibilidadMedico obtenerDisponibilidadPorCodigo(Long codigo){
        for(DisponibilidadMedico d : values()){
            if (Objects.equals(d.codigo, codigo)){
                return d;
            }
        }
        throw new DatoInvalidoException("Codigo de disponibilidad no valido: " + codigo);
    }
}
