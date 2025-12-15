package com.minsait.asistencia.repository;

import com.minsait.asistencia.model.UsuarioRolEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad UsuarioRolEntity
 * Proporciona operaciones CRUD y consultas personalizadas para la relación
 * usuario-rol
 */
@Repository
public interface IUsuarioRolRepository extends JpaRepository<UsuarioRolEntity, Long> {

        List<UsuarioRolEntity> findByUsuarioIdUsuario(Long idUsuario);

}
