package com.minsait.asistencia.repository;

import com.minsait.asistencia.model.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositorio para la entidad UsuarioEntity
 * Proporciona operaciones CRUD y consultas personalizadas para usuarios
 */
@Repository
public interface IUsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

        Optional<UsuarioEntity> findByUsername(String username);
}
