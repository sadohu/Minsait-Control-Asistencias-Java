package com.minsait.asistencia.repository;

import com.minsait.asistencia.model.AsistenciaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad AsistenciaEntity
 * Proporciona operaciones CRUD y consultas personalizadas para asistencias
 */
@Repository
public interface IAsistenciaRepository extends JpaRepository<AsistenciaEntity, Long> {

}
