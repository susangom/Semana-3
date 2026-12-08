package com.susan.pacientes.service;

import com.susan.common.dto.pacientes.PacienteRequest;
import com.susan.common.dto.pacientes.PacienteResponse;
import com.susan.common.service.CrudService;

import java.util.List;

public interface PacienteService extends CrudService<PacienteRequest, PacienteResponse> {

    PacienteResponse obtenerPacientePorIdSinEstado(Long id);
}
