package com.susan.citas.service;

import com.susan.citas.dto.CitaRequest;
import com.susan.citas.dto.CitaResponse;
import com.susan.citas.entity.Cita;
import com.susan.citas.enums.EstadoCita;
import com.susan.citas.mapper.CitaMapper;
import com.susan.citas.repository.CitaRepository;
import com.susan.common.enums.EstadoRegistro;
import com.susan.common.exceptions.RecursoNoEncontradoException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class CitaServiceImpl implements CitaService{
    private final CitaRepository citaRepository;
    private final CitaMapper citaMapper;
    @Override
    public List<CitaResponse> listar() {
        log.info("Listando todas las citas activas");
        return citaRepository.findAllByEstadoRegistro(EstadoRegistro.ACTIVO).stream()
                .map( cita -> citaMapper.entidadAResponse(
                        cita,
                        null,
                        null
                )).toList();
    }

    @Override
    public CitaResponse obtenerPorId(Long id) {
        return citaMapper.entidadAResponse(obtenerCitaOException(id));
    }
    @Override
    public CitaResponse registrar(CitaRequest request) {
        log.info("Registrando nueva cita...");
        Cita cita = citaMapper.requestAEntidad(request) ;
        citaRepository.saveAndFlush(cita);
        log.info("Cita Registrada");
        return citaMapper.entidadAResponse(cita, null, null);
    }

    @Override
    public CitaResponse actualizar(CitaRequest request, Long id) {
        Cita cita = obtenerCitaOException(id);
        log.info("Actualizando cita con id: {}", id);
        cita.actualizar(
                request.idPaciente(),
                request.idMedico(),
                request.fechaCita(),
                request.sintomas());
        log.info("Cita con id {} actualizada", id);
        return citaMapper.entidadAResponse(cita, null, null);
    }
    @Override
    public void actualizarEstadoCita(Long idCita, Long idEstaoCita) {
        Cita cita = obtenerCitaOException(idCita);
        log.info("Actualizandoestado cita con id: {}", idCita);
        cita.actualizarEstadoCita(
                EstadoCita.obtenerEstadoCitaPorCodigo(idEstaoCita));
        citaRepository.saveAndFlush(cita);
        log.info("Estado de la cita con id {} actualizando", idCita);
    }

    @Override
    public void eliminar(Long id) {
        Cita cita = obtenerCitaOException(id);
        log.info("Eliminando cita con id: {}", id);
        cita.eliminar();
        citaRepository.saveAndFlush(cita);
        log.info("Cita con id: {} ha sido marcada como eliminada", id);

    }
    private Cita obtenerCitaOException(Long id){
        log.info("Buscando cita con id: {}", id);

        return citaRepository.findById(id).orElseThrow(()->
                new RecursoNoEncontradoException(
                        "Cita no encontrada con id: " + id));
    }

}
