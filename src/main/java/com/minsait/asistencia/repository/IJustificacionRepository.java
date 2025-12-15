package com.minsait.asistencia.repository;

import com.minsait.asistencia.model.JustificacionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad JustificacionEntity
 * Proporciona operaciones CRUD y consultas personalizadas para justificaciones
 */
@Repository
public interface IJustificacionRepository extends JpaRepository<JustificacionEntity, Long> {

}
