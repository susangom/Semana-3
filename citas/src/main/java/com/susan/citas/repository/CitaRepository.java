package com.susan.citas.repository;

import com.susan.citas.entity.Cita;
import com.susan.common.enums.EstadoRegistro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {
    List<Cita> findAllByEstadoRegistro(EstadoRegistro estadoRegistro);
}
