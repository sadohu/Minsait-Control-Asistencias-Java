package com.minsait.asistencia.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.minsait.asistencia.model.EstadoJustificacionEntity;

@Repository
public interface IEstadoJustificacionRepository extends JpaRepository<EstadoJustificacionEntity, Long> {

}
