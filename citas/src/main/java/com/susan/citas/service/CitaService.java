package com.susan.citas.service;

import com.susan.citas.dto.CitaRequest;
import com.susan.citas.dto.CitaResponse;
import com.susan.common.service.CrudService;

public interface CitaService extends CrudService <CitaRequest, CitaResponse> {
    void actualizarEstadoCita(Long idCita, Long idEstaoCita);
}
