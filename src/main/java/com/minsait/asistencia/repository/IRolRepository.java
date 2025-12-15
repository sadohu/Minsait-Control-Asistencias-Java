package com.minsait.asistencia.repository;

import com.minsait.asistencia.model.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad RolEntity
 * Proporciona operaciones CRUD y consultas personalizadas para roles
 */
@Repository
public interface IRolRepository extends JpaRepository<RolEntity, Long> {

    /**
     * Busca un rol por su nombre
     * 
     * @param nombre Nombre del rol (EMPLEADO, SUPERVISOR, ADMINISTRADOR)
     * @return Optional con el rol si existe
     */
    Optional<RolEntity> findByNombre(String nombre);

    /**
     * Verifica si existe un rol con el nombre especificado
     * 
     * @param nombre Nombre del rol
     * @return true si existe, false en caso contrario
     */
    boolean existsByNombre(String nombre);
}
