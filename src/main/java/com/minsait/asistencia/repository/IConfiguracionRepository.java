package com.minsait.asistencia.repository;

import com.minsait.asistencia.model.ConfiguracionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositorio para la entidad ConfiguracionEntity
 * Proporciona operaciones CRUD y consultas personalizadas para configuraciones
 */
@Repository
public interface IConfiguracionRepository extends JpaRepository<ConfiguracionEntity, Long> {

}
