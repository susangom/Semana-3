package com.susan.medicos.service;

import com.susan.common.dto.medicos.MedicoRequest;
import com.susan.common.dto.medicos.MedicoResponse;
import com.susan.common.service.CrudService;

public interface MedicoService extends CrudService<MedicoRequest, MedicoResponse> {

    MedicoResponse obtenerMedicoPorIdSinEstado(Long id);
    void actualizarDisponibilidadMedico(Long idMedico, Long idDisponibilidad);
}
